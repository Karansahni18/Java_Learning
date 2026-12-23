import java.util.List;

class Transaction {
    private final String transactionId;
    private final double amount;
    private final String status; // e.g., "APPROVED", "PENDING", "REJECTED"

    public Transaction(String transactionId, double amount, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}

public class Main {

    public static boolean isValidBatch(List<Transaction> transactions) {
        // Rule 1: At least one transaction must exist
        if (transactions == null || transactions.isEmpty()) {
            return false;
        }

        // Rule 2: Every transaction must have a positive amount (> 0)
        boolean allPositive = transactions.stream()
                .allMatch(t -> t.getAmount() > 0);

        // Rule 3: No transaction may have status "REJECTED" (i.e., none match "REJECTED")
        boolean noRejected = transactions.stream()
                .noneMatch(t -> "REJECTED".equalsIgnoreCase(t.getStatus()));

        // Rule 4: At least one transaction must have status "APPROVED"
        boolean hasApproved = transactions.stream()
                .anyMatch(t -> "APPROVED".equalsIgnoreCase(t.getStatus()));

        return allPositive && noRejected && hasApproved;
    }

    public static void main(String[] args) {
        // Test Batch 1: Valid batch (All positive, no REJECTED, at least one APPROVED)
        List<Transaction> batch1 = List.of(
                new Transaction("TX1", 500.0, "APPROVED"),
                new Transaction("TX2", 1200.0, "PENDING")
        );
        System.out.println("Batch 1 Valid? " + isValidBatch(batch1)); // Expected: true

        // Test Batch 2: Empty batch (Fails Rule 1)
        List<Transaction> batch2 = List.of();
        System.out.println("Batch 2 Valid? " + isValidBatch(batch2)); // Expected: false

        // Test Batch 3: Missing an APPROVED transaction (Fails Rule 4)
        List<Transaction> batch3 = List.of(
                new Transaction("TX3", 300.0, "PENDING"),
                new Transaction("TX4", 450.0, "PENDING")
        );
        System.out.println("Batch 3 Valid? " + isValidBatch(batch3)); // Expected: false
    }
}