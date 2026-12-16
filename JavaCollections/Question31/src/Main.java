import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentHashMap<String, Integer> accountCounts = new ConcurrentHashMap<>();
        String targetAccount = "ACC-999";

        int numThreads = 5;
        int incrementPerThread = 1000;

        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        CountDownLatch latch = new CountDownLatch(numThreads);

        for(int i = 0; i < numThreads; i++) {
            executor.submit(() -> {
                try {
                    for(int j = 0; j < incrementPerThread; j++) {
                        recordTransaction(accountCounts, targetAccount);
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        int finalCount = accountCounts.getOrDefault(targetAccount, 0);
        int expectedCount = numThreads  * incrementPerThread;

        System.out.println("Target Account:   " + targetAccount);
        System.out.println("Final Count:      " + finalCount);
        System.out.println("Expected Count:   " + expectedCount);
        System.out.println("No updates lost?  " + (finalCount == expectedCount));
    }

    public static void recordTransaction(ConcurrentHashMap<String, Integer> counts,
                                         String accountId) {

        counts.merge(accountId, 1, Integer::sum);
    }
}
