class BankAccount {

    private String owner;
    private double balance;

    BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    class AccountDetails {

        void printDetails() {
            // Your code
            System.out.printf("Owner: %s, Balance: %.2f%n",owner,balance);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Karan", 5000);
        BankAccount account2 = new BankAccount("Rahul", 8000);

        BankAccount.AccountDetails details1 = account1.new AccountDetails();
        BankAccount.AccountDetails details2 = account2.new AccountDetails();

        details1.printDetails();
        details2.printDetails();
    }
}