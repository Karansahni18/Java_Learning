import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> history = new ArrayList<>();

        history.add("DEPOSIT");
        history.add("WITHDRAWAL");

        BankAccount account = new BankAccount("ACC101", history);

        history.add("TRANSFER");

        List<String> exposed = account.getTransactions();

//        exposed.clear();

        System.out.println(account.getTransactions());
    }
}

final class BankAccount {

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