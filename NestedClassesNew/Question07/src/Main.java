public class Main {

    public static void main(String[] args) {

        Bank.Account account = new Bank("State Bank" +
                " of India").new Account(12345);

        account.displayAccountDetails();
    }
}

class Bank {

    private String bankName;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    void displayBankName() {
        System.out.printf("Bank: %s%n", bankName);
    }

    class Account {

        private int accountNumber;

        public Account(int accountNumber) {
            this.accountNumber = accountNumber;
        }

        void displayAccountDetails() {

            System.out.printf("Account Number: %d%n" , accountNumber);
            displayBankName();
        }
    }
}
