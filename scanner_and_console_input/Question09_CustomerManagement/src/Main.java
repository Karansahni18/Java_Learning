public class Main {

    public static void main(String[] args) {

        Customer customer1 = new Customer();

        customer1.displayCustomer();

        System.out.println();

        Customer customer2 = new Customer(
                "Karan Sahni",
                "karan@gmail.com"
        );

        customer2.displayCustomer();

        System.out.println();

        Customer customer3 = new Customer(
                "Ayush",
                "ayush@gmail.com",
                2500
        );

        customer3.displayCustomer();

        System.out.println();

        customer3.deposit(1500);

        customer3.withdraw(1000);

        customer3.withdraw(5000);

        System.out.println();

        customer3.displayCustomer();

        Customer customer =
                new Customer(null, "", -500);
        customer.displayCustomer();
    }
}