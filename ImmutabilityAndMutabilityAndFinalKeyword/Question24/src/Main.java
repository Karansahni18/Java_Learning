import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        Address address =
                new Address("Jaipur", "India");

        Transaction t1 =
                new Transaction(101, 5000, "Salary");

        Transaction t2 =
                new Transaction(102, 2000, "Shopping");

        List<Transaction> transactions =
                new ArrayList<>();

        transactions.add(t1);
        transactions.add(t2);

        BankAccount account =
                new BankAccount(
                        "ACC1001",
                        "Karan",
                        address,
                        transactions
                );

        // --------------------------------
        // Mutate ORIGINAL objects
        // --------------------------------

        address.setCity("Delhi");

        t1.setAmount(999999);

        transactions.clear();

        // --------------------------------
        // Check BankAccount
        // --------------------------------

        System.out.println(account.getAddress().getCity());

        System.out.println(
                account.getTransactions().size()
        );

        System.out.println(
                account.getTransactions()
                        .get(0)
                        .getAmount()
        );

        // --------------------------------
        // Try to mutate objects obtained
        // through getters
        // --------------------------------

        Address returnedAddress =
                account.getAddress();

        returnedAddress.setCity("Mumbai");

        Transaction returnedTransaction =
                account.getTransactions().get(0);

        returnedTransaction.setAmount(1);

        // Internal state should remain unchanged
        System.out.println(
                account.getAddress().getCity()
        );

        System.out.println(
                account.getTransactions()
                        .get(0)
                        .getAmount()
        );

        // --------------------------------
        // Try to modify returned collection
        // --------------------------------

        try {

            account.getTransactions().clear();

        } catch (UnsupportedOperationException e) {

            System.out.println(
                    "Transaction list cannot be modified."
            );
        }
    }
}

class Address {

    private String city;
    private String country;

    public Address(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}

class Transaction {

    private final long transactionId;
    private double amount;
    private String description;

    public Transaction(
            long transactionId,
            double amount,
            String description) {

        this.transactionId = transactionId;
        this.amount = amount;
        this.description = description;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

final class BankAccount {

    private final String accountNumber;
    private final String ownerName;
    private final Address address;
    private final List<Transaction> transactions;


    BankAccount(String accountNumber, String ownerName, Address address,
                List<Transaction> transactions) {
        this.accountNumber = Objects.requireNonNull(accountNumber,
                "accountNumber cannot be null");
        this.ownerName = Objects.requireNonNull(ownerName,
                "ownerName cannot be null");
        this.address = address == null ? null :
                new Address(address.getCity(), address.getCountry());
        List<Transaction> safeTransactions = new ArrayList<>();

        if(transactions != null) {
            for (Transaction transaction : transactions) {
                safeTransactions.add(new Transaction(transaction.getTransactionId(),
                        transaction.getAmount(), transaction.getDescription()));
            }
        }

        this.transactions = List.copyOf(safeTransactions);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public Address getAddress() {
        return address == null ? null : new Address(address.getCity(),
                address.getCountry());
    }

    public List<Transaction> getTransactions() {
        List<Transaction> safeTransactions = new ArrayList<>();
        for (Transaction t : this.transactions) {
            safeTransactions.add(new Transaction(
                    t.getTransactionId(),
                    t.getAmount(),
                    t.getDescription()
            ));
        }

        return List.copyOf(safeTransactions);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof BankAccount that)) {
            return false;
        }

        return accountNumber.equals(that.accountNumber);
    }

    @Override
    public int hashCode() {
        return accountNumber.hashCode();
    }
}