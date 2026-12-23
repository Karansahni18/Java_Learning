import java.util.*;
import java.util.stream.Collectors;

record Transaction(String id, double amount, String status) {}

public class TransactionAnalytics {

    public static Map<Boolean, DoubleSummaryStatistics> partitionAndSummarize(List<Transaction> transactions) {
        return transactions.stream().collect(
                Collectors.partitioningBy(
                        t -> "SUCCESS".equals(t.status()),
                        Collectors.summarizingDouble(Transaction::amount)
                )
        );
    }

    public static void printSummary(Map<Boolean, DoubleSummaryStatistics> summaryMap) {
        summaryMap.forEach((isSuccess, stats) -> {
            System.out.println("Status [Success = " + isSuccess + "]: " +
                    "Count = " + stats.getCount() + ", " +
                    "Total = " + stats.getSum() + ", " +
                    "Average = " + (stats.getCount() > 0 ? stats.getAverage() : 0.0));
        });
    }

    public static void main(String[] args) {
        // Test Case 1: All Successful
        List<Transaction> allSuccess = List.of(
                new Transaction("T1", 150.0, "SUCCESS"),
                new Transaction("T2", 300.0, "SUCCESS")
        );
        System.out.println("--- All Successful Test ---");
        printSummary(partitionAndSummarize(allSuccess));

        // Test Case 2: No Successful transactions
        List<Transaction> noneSuccess = List.of(
                new Transaction("T3", 100.0, "FAILED"),
                new Transaction("T4", 250.0, "PENDING")
        );
        System.out.println("\n--- No Successful Test ---");
        printSummary(partitionAndSummarize(noneSuccess));
    }
}