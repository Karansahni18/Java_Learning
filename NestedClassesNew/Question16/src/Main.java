public class Main {

    public static void main(String[] args) {

        Bank.Account account = new Bank.
                Account("Karan", 123456789L);

        account.displayDetails();
    }
}

class Bank {

    private static String bankName = "HDFC Bank";
    private static String branch = "Jaipur";

    static class Account {

        private String accountHolder;
        private long accountNumber;

        public Account(String accountHolder, long accountNumber) {
            this.accountHolder = accountHolder;
            this.accountNumber = accountNumber;
        }

        void displayDetails() {
            System.out.println("Bank: " + bankName);
            System.out.println("Branch: " + branch);
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Account Number: " + accountNumber);
        }
    }
}