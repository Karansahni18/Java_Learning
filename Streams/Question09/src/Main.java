import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction("TXN001", 800.0, List.of("food", "snacks")),       // Below 1000 (excluded)
                new Transaction("TXN002", 1000.0, List.of("upi", "grocery")),     // Equal to 1000 (included)
                new Transaction("TXN003", 1500.0, List.of("upi", "INVESTMENT")),  // Overlaps "upi", mixed case
                new Transaction("TXN004", 2500.0, List.of("investment", "salary"))// Overlaps "investment", lowercase
        );

        List<String> list = transactions.stream()
                .filter(t -> t.getAmount() > 0)
                .flatMap(t -> t.getTags().stream())
                .map(String::toUpperCase)
                .peek(System.out::println)
                .distinct()
                .peek(System.out::println)
                .sorted()
                .toList();

        System.out.println();

        list.forEach(System.out::println);
    }
}
class Transaction {

    private final String transactionId;
    private final double amount;
    private final List<String> tags;
    public Transaction(String transactionId, double amount, List<String> tags) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.tags = new ArrayList<>(tags);
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getTags() {
        return List.copyOf(tags);
    }
}