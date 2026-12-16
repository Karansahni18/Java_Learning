public class Main {

    public static void main(String[] args) {

//        Branch jaipur = new Branch("Jaipur");
//
//        System.out.println(jaipur.addCustomer("Karan", 500));
//        System.out.println(jaipur.addCustomer("Rahul", 1000));
//        System.out.println(jaipur.addCustomer("Ayush", 750));
//
//        // Duplicate customer
//        System.out.println(jaipur.addCustomer("Karan", 200));
//
//        System.out.println();
//
//        System.out.println(jaipur.addCustomerTransaction("Karan", 1000));
//        System.out.println(jaipur.addCustomerTransaction("Karan", -300));
//        System.out.println(jaipur.addCustomerTransaction("Rahul", 500));
//        System.out.println(jaipur.addCustomerTransaction("Ayush", -100));
//
//        // Customer doesn't exist
//        System.out.println(jaipur.addCustomerTransaction("Aman", 200));
//
//        System.out.println();
//
//        Customer customer = jaipur.findCustomer("Rahul");
//
//        if (customer != null) {
//            System.out.println("Found: " + customer.getName());
//        } else {
//            System.out.println("Customer not found");
//        }
//
//        System.out.println();
//
//        jaipur.printCustomers();

        Bank bank = new Bank("HDFC");

        bank.addBranch("Jaipur");
        bank.addBranch("Delhi");
        bank.addBranch("Mumbai");

        bank.addBranch("Jaipur");

        bank.addCustomer("Jaipur","Karan",500);

        bank.addCustomer("Jaipur","Rahul",1000);

        bank.addCustomer("Delhi","Aman",700);

        bank.addCustomerTransaction("Jaipur","Karan",1000);

        bank.addCustomerTransaction("Jaipur","Karan",-300);

        bank.addCustomerTransaction("Delhi","Aman",500);

        bank.listCustomers("Jaipur");

        System.out.println();

        bank.listCustomers("Delhi");

        System.out.println(bank.addCustomer("London","Alex",500));
        System.out.println(
                bank.addCustomer("Jaipur","Karan",900)
        );
    }
}