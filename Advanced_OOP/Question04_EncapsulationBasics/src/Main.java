public class Main {

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount("Karan", 10000);

        account.displayAccount();

        System.out.println();

        account.deposit(5000);

        account.withdraw(3000);

        account.withdraw(20000);

        account.deposit(-500);

        System.out.println();

        account.displayAccount();
    }
}