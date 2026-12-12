public class CurrentAccount extends BankAccount{

    private double overdraftLimit;

    public CurrentAccount(String holderName, double balance, double overdraftLimit) {
        super(holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void displayAccount() {
        super.displayAccount();
        System.out.format("Overdraft Limit : $%.2f%n", overdraftLimit);
    }

    @Override
    public double calculateBalance() {
        return super.calculateBalance() + overdraftLimit;
    }
}
