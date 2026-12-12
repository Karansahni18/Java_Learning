public class Main {

    public static void main(String[] args) {

        BankAccount account1 =
                new SavingsAccount("Karan", 20000, 6.5);

        BankAccount account2 =
                new CurrentAccount("Rahul", 15000, 5000);

        account1.displayAccount();
        System.out.printf("Final Balance   : %.2f%n",
                account1.calculateBalance());

        System.out.println();

        account2.displayAccount();
        System.out.printf("Final Balance   : %.2f%n",
                account2.calculateBalance());
    }
}