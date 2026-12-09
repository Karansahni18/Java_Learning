public class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private double balance;

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        if(accountHolder == null ||  accountHolder.isBlank()){
            System.out.println("Invalid account holder");
            return;
        } else {
            this.accountHolder = accountHolder;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        if(accountNumber > 999999 || accountNumber < 100000){
            System.out.println("Invalid account number");
            return;
        } else {
            this.accountNumber = accountNumber;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Invalid balance");
            return;
        } else {
            this.balance = balance;
        }
    }

    public void deposit(double amount) {
        if(amount <= 0){
            System.out.println("Invalid deposit amount");
            return;
        } else {
            balance += amount;
            System.out.printf("Deposited %.2f to account" , amount);
        }

    }

    public void  withdraw(double amount) {
        if(amount <= 0 || amount > balance){
            System.out.println("Invalid withdrawal amount");
            return;
        } else {
            balance -= amount;
            System.out.printf("Withdrawn %.2f from account" , amount);
        }
    }

    public void displayAccount() {
        System.out.println("========== Bank Account ==========");
        System.out.println("Holder  : " + accountHolder);
        System.out.println("Account : " + accountNumber);
        System.out.printf("Balance : $%.2f%n" , balance);
        System.out.println("==================================");
    }
}
