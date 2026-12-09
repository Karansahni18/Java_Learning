public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.setAccountHolder("Karan Sahni");
        account.setAccountNumber(123456);
        account.setBalance(5000);

        account.displayAccount();

        System.out.println();

        account.deposit(1500);

        System.out.println();

        account.withdraw(2000);

        System.out.println();

        account.withdraw(10000);

        System.out.println();

        account.deposit(-500);

        System.out.println();

        account.displayAccount();
    }
}
