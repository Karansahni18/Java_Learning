public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Karan", 10000);
        BankAccount account2 = new BankAccount("Rahul", 5000);

        account1.displayAccount();
        account2.displayAccount();

        System.out.println();

        BankAccount.setInterestRate(7.5);

        System.out.println("After changing interest rate:");

        account1.displayAccount();
        account2.displayAccount();

        System.out.println();

        System.out.printf("Interest on %s = ₹%.2f%n",
                account1.getHolderName(),
                account1.calculateInterest());

        System.out.printf("Interest on %s = ₹%.2f%n",
                account2.getHolderName(),
                account2.calculateInterest());
    }
}