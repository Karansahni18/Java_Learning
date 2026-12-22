import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

// 1. Transaction Model
class Transaction {
    private int id;
    private String customer;
    private String type;
    private double amount;
    private boolean successful;

    public Transaction(int id, String customer, String type, double amount, boolean successful) {
        this.id = id;
        this.customer = customer;
        this.type = type;
        this.amount = amount;
        this.successful = successful;
    }

    public int getId() { return id; }
    public String getCustomer() { return customer; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public boolean isSuccessful() { return successful; }

    @Override
    public String toString() {
        return String.format("%d,%s,%s,%.2f,%b", id, customer, type, amount, successful);
    }
}

// 2. Generic Processor Functional Interface
@FunctionalInterface
interface Processor<T, R> {
    R process(T value);
}

// 7. Throwing Processor Interface for Checked Exceptions
@FunctionalInterface
interface ThrowingProcessor<T, R> {
    R process(T value) throws Exception;
}

public class Main {

    // 7. Unchecked Adapter
    public static <T, R> Function<T, R> unchecked(ThrowingProcessor<T, R> processor) {
        return t -> {
            try {
                return processor.process(t);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    public static void main(String[] args) {

        // 1. Dataset with 10+ transactions (edge cases included)
        List<Transaction> transactions = Arrays.asList(
                new Transaction(101, "Priya", "PAYMENT", 15000.0, true),
                new Transaction(102, "Aman", "TRANSFER", 25000.0, true),
                new Transaction(103, "Riya", "PAYMENT", 12000.0, true),
                new Transaction(104, "Aman", "WITHDRAWAL", 5000.0, true),
                new Transaction(105, "Kabir", "REFUND", 8000.0, false),
                new Transaction(106, "Priya", "TRANSFER", 37000.0, true),
                new Transaction(107, "Neha", "PAYMENT", 9000.0, true),
                new Transaction(108, "Riya", "WITHDRAWAL", 3000.0, false),
                new Transaction(109, "Aman", "PAYMENT", 15000.0, true),
                new Transaction(110, "Karan", "TRANSFER", 40000.0, true)
        );

        // 10. Supplier for Report ID
        Supplier<String> reportIdSupplier = () -> "REPORT-2026-001";
        String reportId = reportIdSupplier.get();

        // 3 & 11. Predicates & Primitive Specialization
        Predicate<Transaction> successful = Transaction::isSuccessful;

        // Using primitive specialization ToDoubleFunction & DoublePredicate to prevent boxed object overhead
        ToDoubleFunction<Transaction> amountExtractor = Transaction::getAmount;
        DoublePredicate highValueDoublePred = amount -> amount >= 10000.0;
        Predicate<Transaction> highValue = t -> highValueDoublePred.test(amountExtractor.applyAsDouble(t));

        Predicate<Transaction> payment = t -> "PAYMENT".equals(t.getType());
        Predicate<Transaction> refund = t -> "REFUND".equals(t.getType());
        Predicate<Transaction> transfer = t -> "TRANSFER".equals(t.getType());

        // Composite Predicates using .or()
        Predicate<Transaction> paymentOrTransfer = payment.or(transfer);

        // 4. Transaction Pipeline
        List<String> qualifiedCustomers = transactions.stream()
                .filter(successful)
                .filter(highValue)
                .filter(paymentOrTransfer)
                .map(Transaction::getCustomer)
                .distinct()
                .sorted()
                .limit(3)
                .toList();

        // 5. Generic Transformations using Processor
        Processor<Transaction, String> stringSummaryProcessor = t ->
                String.format("%s - %s - ₹%.0f", t.getCustomer(), t.getType(), t.getAmount());

        Processor<Transaction, Double> doubleAmountProcessor = Transaction::getAmount;

        // 7. Exception Handling & Parsing (Strict vs Safe Processing)
        List<String> rawCsvRecords = Arrays.asList(
                "111,Sneha,PAYMENT,20000,true",
                "INVALID_RECORD", // Malformed record
                "112,Rahul,TRANSFER,50000,true"
        );

        ThrowingProcessor<String, Transaction> parser = csv -> {
            String[] parts = csv.split(",");
            if (parts.length != 5) throw new IllegalArgumentException("Invalid format");
            return new Transaction(
                    Integer.parseInt(parts[0].trim()),
                    parts[1].trim(),
                    parts[2].trim(),
                    Double.parseDouble(parts[3].trim()),
                    Boolean.parseBoolean(parts[4].trim())
            );
        };

        // Safe processing demonstration (skipping invalid rows and continuing pipeline)
        List<Transaction> safeParsedTransactions = rawCsvRecords.stream()
                .map(record -> {
                    try {
                        return Optional.of(parser.process(record));
                    } catch (Exception e) {
                        return Optional.<Transaction>empty();
                    }
                })
                .flatMap(Optional::stream)
                .collect(Collectors.toList());

        // 8. Collection Operations on Map (customer -> total successful amount)
        Map<String, Double> customerTotals = new HashMap<>();

        for (Transaction t : transactions) {
            if (t.isSuccessful()) {
                // merge() accumulates values safely for duplicate keys
                customerTotals.merge(t.getCustomer(), t.getAmount(), Double::sum);
            }
        }

        // computeIfAbsent() ensures a default entry if missing
        customerTotals.computeIfAbsent("GuestCustomer", k -> 0.0);

        // computeIfPresent() modifies existing entries dynamically
        customerTotals.computeIfPresent("Aman", (k, v) -> v + 2000.0); // Loyalty reward bonus

        // replaceAll() normalizes/rounds all values in the map
        customerTotals.replaceAll((k, v) -> Math.round(v * 10.0) / 10.0);

        // 9. Consumer Composition
        List<String> auditLogs = new ArrayList<>();
        Consumer<Transaction> logger = t -> System.out.println("Processing ID: " + t.getId());
        Consumer<Transaction> audit = t -> auditLogs.add("Transaction " + t.getId() + " processed");
        Consumer<Transaction> processingPipeline = logger.andThen(audit);

        // Execute consumer chain on first 3 successful transactions
        transactions.stream().filter(successful).limit(3).forEach(processingPipeline);

        // Calculate total successful amount
        double totalSuccessfulAmount = transactions.stream()
                .filter(successful)
                .mapToDouble(Transaction::getAmount)
                .sum();

        // 12. Final Report Output
        System.out.println("\n========== TRANSACTION REPORT ==========");
        System.out.println("Report ID: " + reportId);

        System.out.println("\nQualified Customers:");
        for (int i = 0; i < qualifiedCustomers.size(); i++) {
            System.out.println((i + 1) + ". " + qualifiedCustomers.get(i));
        }

        System.out.println("\nTotal Successful Amount:\n₹" + totalSuccessfulAmount);

        System.out.println("\nCustomer Totals:");
        customerTotals.forEach((cust, amt) ->
                System.out.printf("%-6s -> ₹%.1f\n", cust, amt)
        );

        System.out.println("\nAudit:");
        auditLogs.forEach(System.out::println);
        System.out.println("=========================================");
    }
}