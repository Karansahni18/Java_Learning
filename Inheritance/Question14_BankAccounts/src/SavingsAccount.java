public class SavingsAccount extends BankAccount{

    private double interestRate;

    public SavingsAccount(String holderName, double balance, double interestRate) {
        super(holderName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void displayAccount() {
        super.displayAccount();
        System.out.format("Interest rate   : %.2f%n", interestRate);
    }

    @Override
    public double calculateBalance() {
        return super.calculateBalance() + (super.calculateBalance() * interestRate/100);
    }
}
