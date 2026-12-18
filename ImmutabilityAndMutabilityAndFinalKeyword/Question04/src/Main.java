import java.util.ArrayList;
import java.util.List;

class Account {

    private final int id;
    private final List<String> transactions = new ArrayList<>();
    private static final int MAX_TRANSACTIONS;

    static {
        MAX_TRANSACTIONS = 3;
    }

    Account(int id) {
        this.id = id;
    }

    void addTransaction(String transaction) {
        transactions.add(transaction);
    }

    void printTransactions() {
        System.out.println(transactions);
    }

    void printId() {
        System.out.println(id);
    }
}

public class Main {
    public static void main(String[] args) {
        Account account = new Account(101);

        account.addTransaction("Deposit");
        account.addTransaction("Withdrawal");

        account.printId();
        account.printTransactions();

        // Analyze these statements individually:
//         account.id = 202;
//         account.transactions = new ArrayList<>();
//         Account.MAX_TRANSACTIONS = 10;
    }
}