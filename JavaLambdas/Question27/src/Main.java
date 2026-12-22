import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
                new Transaction("Karan", "UPI", 15000, true),
                new Transaction("Rahul", "CARD", 8500, true),
                new Transaction("Priya", "UPI", 22000, true),
                new Transaction("Aman", "CARD", 4500, false),
                new Transaction("Neha", "UPI", 12000, true),
                new Transaction("Riya", "NET_BANKING", 30000, true),
                new Transaction("Karan", "CARD", 9000, true),
                new Transaction("Priya", "CARD", 18000, true),
                new Transaction("Vikas", "UPI", 7000, true),
                new Transaction("Arjun", "NET_BANKING", 25000, false),
                new Transaction("Neha", "CARD", 14000, true),
                new Transaction("Riya", "UPI", 27000, true)
        );

        List<String> result = transactions.stream()
                // 1, 2, 3. Filter criteria (combined logically for a single pass check)
                .filter(t -> t.isSuccessful() && t.getAmount() >= 10000 && !"CARD".equals(t.getType()))
                // Debugging requirement: Observe items surviving filters
                .peek(t -> System.out.println("Qualified transaction: " + t))
                // 4. Extract customer names
                .map(Transaction::getCustomer)
                // 5. Eliminate duplicate names early
                .distinct()
                // 6. Sort remaining names alphabetically
                .sorted()
                // 7. Limit output size
                .limit(3)
                // 8. Collect results
                .toList();

        System.out.println("\nFinal Result: " + result);
    }
}
class Transaction {

    private String customer;
    private String type;
    private double amount;
    private boolean successful;

    public Transaction(String customer, String type,
                       double amount, boolean successful) {
        this.customer = customer;
        this.type = type;
        this.amount = amount;
        this.successful = successful;
    }

    public String getCustomer() {
        return customer;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isSuccessful() {
        return successful;
    }

    @Override
    public String toString() {
        return customer + " - " + type + " - " + amount;
    }
}
