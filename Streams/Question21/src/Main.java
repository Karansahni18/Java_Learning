import java.util.*;
import java.util.stream.Collectors;

record Transaction(String transactionId, String status, double amount) {}

public class Main {

    public static Map<String, List<String>> groupAndFilterTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(tx -> tx.amount() >= 1000.0) // Upstream filter or downstream filtering
                .collect(Collectors.groupingBy(
                        Transaction::status,
                        // Collectors.collectingAndThen removes duplicate IDs while maintaining a List result
                        Collectors.collectingAndThen(
                                Collectors.mapping(Transaction::transactionId, Collectors.toSet()),
                                set -> new ArrayList<>(set)
                        )
                ));
    }
}