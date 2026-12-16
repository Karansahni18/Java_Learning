import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name;
    private ArrayList<Double> transactions;

    public Customer(String name , double initialTransaction) {

        this.name = name;
        transactions = new ArrayList<>();
        transactions.add(initialTransaction);
    }

    public void addTransaction(double amount) {

        if(amount == 0) return;
        transactions.add(amount);
    }

    public String getName() {

        return name;
    }

    public List<Double> getTransactions() {

        return transactions;
    }

    public void printTransactions() {

        System.out.printf("Transactions for %s%n" , name);

        for (Double transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
