import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // Bounded queue with a strict capacity of 3
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(3);

        // Latches for deterministic coordination without arbitrary Thread.sleep() calls
        CountDownLatch producerBlockedLatch = new CountDownLatch(1);
        CountDownLatch allTasksConsumedLatch = new CountDownLatch(5);

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Producer Thread
        executor.submit(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String task = "Task-" + i;
                    System.out.println("[Producer] Attempting to put: " + task);

                    // put() will block here when the queue reaches its capacity of 3 (on Task-4)
                    queue.put(task);
                    System.out.println("[Producer] Successfully put: " + task);

                    // Signal once the queue has hit capacity and the next put() is about to block
                    if (i == 3) {
                        System.out.println("[Producer] Queue is now full (capacity 3). Next put() will block.");
                        producerBlockedLatch.countDown();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer Thread
        executor.submit(() -> {
            try {
                // Wait deterministically until the producer has filled the queue and blocked
                producerBlockedLatch.await();
                System.out.println("[Consumer] Producer is blocked. Taking an item to free space...");

                // take() removes an item and unblocks the waiting producer
                String task = queue.take();
                System.out.println("[Consumer] Taken: " + task + " (Unblocked producer)");
                allTasksConsumedLatch.countDown();

                // Consume the remaining tasks as they arrive
                for (int i = 0; i < 4; i++) {
                    String remainingTask = queue.take();
                    System.out.println("[Consumer] Taken: " + remainingTask);
                    allTasksConsumedLatch.countDown();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Wait for all 5 tasks to be successfully processed before terminating
        allTasksConsumedLatch.await();
        executor.shutdownNow();
        System.out.println("[Main] Pipeline execution completed successfully.");
    }
}
