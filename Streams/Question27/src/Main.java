import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    record Transaction(
            String id,
            double amount,
            String status
    ) {}

    public static void main(String[] args) {

    }

    public static Map<String, Double> totalSuccessfulAmountByStatus(
            List<Transaction> transactions) {

        if(transactions == null ) {
            return Map.of();
        }

        return transactions.parallelStream()
                .filter(t -> t != null)
                .filter(t -> t.status != null && t.status.equalsIgnoreCase("SUCCESS"))
                .filter(t -> t.amount() >= 0.0)
                .collect(Collectors.groupingByConcurrent(
                        Transaction::status,
                        Collectors.summingDouble(Transaction::amount)
                ));
    }
}
