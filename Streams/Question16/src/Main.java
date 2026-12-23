import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Transaction> mix = List.of(
                new Transaction("T1", 500.0, "SUCCESS"),   // Below 1000 (ignored)
                new Transaction("T2", 1500.0, "PENDING"),  // Not SUCCESS (ignored)
                new Transaction("T3", 1000.0, "SUCCESS"),  // Exactly 1000 (included)
                new Transaction("T4", 2500.0, "SUCCESS")   // Above 1000 (included)
        );

        List<Transaction> noSuccess = List.of(
                new Transaction("T5", 5000.0, "FAILED")
        );

        System.out.println(calculateSuccessfulLargeTransactions(mix));
        System.out.println(calculateSuccessfulLargeTransactions(noSuccess));
    }

    public static double calculateSuccessfulLargeTransactions(List<Transaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return 0.0;
        }

        return transactions.stream()
                .filter(n -> n.getAmount() >= 1000)
                .filter(n -> n.getStatus().equalsIgnoreCase("SUCCESS"))
                .mapToDouble(Transaction::getAmount)
                .reduce(0.0, Double::sum);
    }
}

class Transaction {
    private final String transactionId;
    private final double amount;
    private final String status;

    public Transaction(String transactionId, double amount, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}