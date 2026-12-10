public class BankAccount {

    private String holderName;
    private double balance;
    private static double interestRate = 5.0;

    public BankAccount(String holderName, double balance) {
        this.holderName = holderName;
        this.balance = balance;
    }

    public static void setInterestRate(double rate) {
        if (rate < 0) {
            System.out.println("Invalid interest rate.");
            return;
        }

        interestRate = rate;
    }

    public double calculateInterest() {

        return balance * interestRate/100;
    }

    public void displayAccount() {
        System.out.println("========== Account ==========");
        System.out.println("Holder   : " + holderName);
        System.out.printf("Balance  : ₹%.2f%n", balance);
        System.out.printf("Interest : %.2f%%%n", interestRate);
        System.out.println("=============================");
    }

    public String getHolderName() {
        return holderName;
    }
}
