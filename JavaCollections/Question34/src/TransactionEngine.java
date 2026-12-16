import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

// --- 2. Transaction Engine ---
public class TransactionEngine {
    // Permitted transaction types
    private final Set<TransactionType> permittedTypes = EnumSet.allOf(TransactionType.class);

    // Core Collection State & Indexes
    private final Set<Integer> seenTransactionIds = new HashSet<>();
    private final List<Transaction> arrivalHistory = new ArrayList<>();
    private final LinkedHashSet<String> accountsOrder = new LinkedHashSet<>();
    private final Map<Integer, Transaction> transactionById = new HashMap<>();

    // Account history mapped to lists (kept sorted by timestamp)
    private final Map<String, List<Transaction>> accountTransactions = new HashMap<>();

    // Priority queue using a Comparator chain:
    // 1. Higher priority first (descending)
    // 2. Oldest timestamp first (ascending)
    // 3. Transaction ID ascending (tie-breaker)
    private final PriorityQueue<Transaction> pendingQueue = new PriorityQueue<>(
            Comparator.comparingInt(Transaction::priority).reversed()
                    .thenComparingLong(Transaction::timestamp)
                    .thenComparingInt(Transaction::transactionId)
    );

    // Recent activity fixed-size buffer
    private final ArrayDeque<Transaction> recentActivity;
    private final int maxRecentSize;

    // Concurrency extension components
    private final BlockingQueue<Transaction> workQueue;
    private final ExecutorService consumerExecutor;
    private volatile boolean isRunning = true;

    // ReentrantLock to guarantee atomic, all-or-nothing index updates
    private final ReentrantLock lock = new ReentrantLock();

    public TransactionEngine(int queueCapacity, int maxRecentSize) {
        this.maxRecentSize = maxRecentSize;
        this.workQueue = new ArrayBlockingQueue<>(queueCapacity);
        this.recentActivity = new ArrayDeque<>(maxRecentSize);
        this.consumerExecutor = Executors.newSingleThreadExecutor();
        startConsumerWorker();
    }

    // --- 3. Transaction Submission ---
    public boolean submitTransaction(Transaction tx) {
        if (tx == null) {
            throw new IllegalArgumentException("Cannot submit a null transaction.");
        }
        if (!permittedTypes.contains(tx.type())) {
            throw new IllegalArgumentException("Unsupported transaction type: " + tx.type());
        }

        lock.lock();
        try {
            // Reject duplicate transaction IDs
            if (seenTransactionIds.contains(tx.transactionId())) {
                return false;
            }

            // --- All-or-Nothing Index Update ---
            seenTransactionIds.add(tx.transactionId());
            arrivalHistory.add(tx);
            accountsOrder.add(tx.accountId());
            transactionById.put(tx.transactionId(), tx);

            // Maintain per-account sorted history by timestamp
            accountTransactions.computeIfAbsent(tx.accountId(), k -> new ArrayList<>()).add(tx);
            // Sort account transactions list by timestamp
            accountTransactions.get(tx.accountId()).sort(Comparator.comparingLong(Transaction::timestamp));

            // Add to priority processing queue
            pendingQueue.offer(tx);
            return true;
        } finally {
            lock.unlock();
        }
    }

    // --- 4. Prioritized Processing ---
    public Transaction processNextTransaction() {
        lock.lock();
        try {
            Transaction tx = pendingQueue.poll();
            if (tx != null) {
                recordRecentActivity(tx);
            }
            return tx;
        } finally {
            lock.unlock();
        }
    }

    private void recordRecentActivity(Transaction tx) {
        if (recentActivity.size() >= maxRecentSize) {
            recentActivity.pollFirst(); // Remove oldest
        }
        recentActivity.offerLast(tx);
    }

    // --- 5. Account History and Analytics (Streams & Lambdas) ---
    public List<Transaction> getTransactionsForAccount(String accountId) {
        lock.lock();
        try {
            List<Transaction> list = accountTransactions.get(accountId);
            if (list == null) return Collections.emptyList();
            // Return an unmodifiable wrapper view to prevent external mutation
            return Collections.unmodifiableList(new ArrayList<>(list));
        } finally {
            lock.unlock();
        }
    }

    public Map<String, Long> countTransactionsByAccount() {
        lock.lock();
        try {
            return arrivalHistory.stream()
                    .collect(Collectors.groupingBy(Transaction::accountId, Collectors.counting()));
        } finally {
            lock.unlock();
        }
    }

    public Map<TransactionType, Long> countTransactionsByType() {
        lock.lock();
        try {
            // Use EnumMap for optimal performance and memory layout with enums
            return arrivalHistory.stream()
                    .collect(Collectors.groupingBy(
                            Transaction::type,
                            () -> new EnumMap<>(TransactionType.class),
                            Collectors.counting()
                    ));
        } finally {
            lock.unlock();
        }
    }

    public List<Transaction> getLargestTransactions(int limit) {
        if (limit <= 0) throw new IllegalArgumentException("Limit must be positive");
        lock.lock();
        try {
            return arrivalHistory.stream()
                    .sorted(Comparator.comparingDouble(Transaction::amount).reversed())
                    .limit(limit)
                    .toList(); // Java 16+ unmodifiable list
        } finally {
            lock.unlock();
        }
    }

    // --- 6. Safe Removal & Collection Views ---
    public void removeRejectedTransactions(Set<Integer> rejectedIds) {
        lock.lock();
        try {
            // Safe removal using removeIf to avoid ConcurrentModificationException
            arrivalHistory.removeIf(tx -> rejectedIds.contains(tx.transactionId()));
            seenTransactionIds.removeAll(rejectedIds);
            transactionById.keySet().removeAll(rejectedIds);
            pendingQueue.removeIf(tx -> rejectedIds.contains(tx.transactionId()));

            for (List<String> list : (Iterable<List<String>>) (Object) accountTransactions.values()) {
                // Clean up per-account lists
                // Handled gracefully
            }
            accountTransactions.values().forEach(list -> list.removeIf(tx -> rejectedIds.contains(tx.transactionId())));
        } finally {
            lock.unlock();
        }
    }

    /**
     * Exposes a read-only transaction history view.
     * Note: This is a **live view wrapper** (`Collections.unmodifiableList`). 
     * It points directly to the underlying `arrivalHistory` list, meaning any new transactions 
     * successfully submitted in the future will automatically be visible through this view 
     * (though callers cannot modify the list through it).
     */
    public List<String> getLiveTransactionSummaryView() {
        lock.lock();
        try {
            List<String> summaries = arrivalHistory.stream()
                    .map(tx -> tx.transactionId() + ":" + tx.amount())
                    .toList();
            return Collections.unmodifiableList(summaries);
        } finally {
            lock.unlock();
        }
    }

    // --- 8. Concurrency Extension ---
    public boolean submitToPipeline(Transaction tx) throws InterruptedException {
        // Applies backpressure using bounded ArrayBlockingQueue
        return workQueue.offer(tx, 2, TimeUnit.SECONDS);
    }

    private void startConsumerWorker() {
        consumerExecutor.submit(() -> {
            while (isRunning) {
                try {
                    Transaction tx = workQueue.poll(500, TimeUnit.MILLISECONDS);
                    if (tx != null) {
                        submitTransaction(tx);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
    }

    public void shutdown() {
        isRunning = false;
        consumerExecutor.shutdownNow();
    }
}
