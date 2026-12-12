public class BankAccount {

    private String holderName;
    private double balance;

    public BankAccount(String holderName, double balance) {
        this.holderName = holderName;
        this.balance = balance;
    }

    public void displayAccount() {

        System.out.println("Holder          : " + holderName);
        System.out.printf("Balance         : $%.2f%n", balance);
    }

    public double calculateBalance() {
        return balance;
    }
}
