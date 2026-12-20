public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank("State Bank of India", "Jaipur");

        Bank.Account account = bank.new Account(101,"Karan");

        account.display();
    }
}

class Bank {

    private String bankName;
    private String branch;

    public Bank(String bankName, String branch) {
        this.bankName = bankName;
        this.branch = branch;
    }

    class Account {

        private int accountNumber;
        private String accountHolder;
        private String accountDescription;

        public Account(int accountNumber, String accountHolder) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            this.accountDescription = accountNumber + " - " + accountHolder
            + " - " + bankName + " - " + branch;
        }

        void display() {

            System.out.printf("Account: %d%n", accountNumber);
            System.out.printf("Holder: %s%n", accountHolder);
            System.out.printf("Bank: %s%n", bankName);
            System.out.printf("Branch: %s%n", branch);
            System.out.printf("Description: %s%n", accountDescription);

        }
    }
}