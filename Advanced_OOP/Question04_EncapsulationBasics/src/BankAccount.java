public class BankAccount {

    private String holderName;
    private double balance;

    public BankAccount(String holderName, double balance) {
        this.holderName = holderName;
        this.balance = balance < 0 ? 0 : balance;
    }

    public void deposit(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            this.balance += amount;
            System.out.printf("Deposited : %.2f%n" , amount);
        }
    }

    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount");
        } else if(amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            this.balance -= amount;
            System.out.printf("Withdrawn : %.2f%n" , amount);
        }
    }

    public void displayAccount() {
        System.out.println("Name     : " + holderName);
        System.out.printf("Balance  : %.2f%n" , balance);
    }
}
