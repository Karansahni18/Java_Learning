public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank("HDFC Bank", 50000.00);
        bank.displayAccount();
    }
}

class Bank {

    private final String bankName;
    private final double balance;

    public Bank(String bankName, double balance) {
        this.bankName = bankName;
        this.balance = balance;
    }

    void displayAccount() {

        class Account {

            void display() {
                System.out.printf("Bank: %s%n", bankName);
                System.out.printf("Balance: %.2f%n", balance);
            }
        }

        Account account = new Account();
        account.display();
    }

}