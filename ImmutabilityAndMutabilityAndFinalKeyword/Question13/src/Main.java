import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> transactions = new ArrayList<>();

        transactions.add("DEPOSIT ₹10,000");

        BankAccount account = new BankAccount("ACC101", transactions);

        transactions.add("WITHDRAW ₹2,000");

        System.out.println(account.getTransactions());

    }
}

class BankAccount {

    private final String accountNumber;
    private final List<String> transactions;

    public BankAccount(String accountNumber, List<String> transactions) {
        this.accountNumber = accountNumber;
        this.transactions = new ArrayList<>(transactions);
    }

    public List<String> getTransactions() {
        return List.copyOf(transactions);
    }
}