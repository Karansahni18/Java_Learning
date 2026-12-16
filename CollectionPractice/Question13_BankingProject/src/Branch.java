import java.util.ArrayList;
import java.util.List;

public class Branch {

    private String name;
    private List<Customer> customers;

    public String getName() {
        return name;
    }

    public Branch(String name) {
        this.name = name;
        customers = new ArrayList<>();
    }

    public boolean addCustomer(String customerName , double initialTransaction) {

        if(findCustomer(customerName) == null) {
            customers.add(new Customer(customerName , initialTransaction));
            return true;
        }

        return false;
    }

    public Customer findCustomer(String customerName) {

        for(Customer customer : customers) {
            if(customer.getName().equals(customerName)) {
                return customer;
            }
        }

        return null;
    }

    public boolean addCustomerTransaction(String customerName , double amount) {

        Customer customer = findCustomer(customerName);
        if(customer != null) {
            customer.addTransaction(amount);
            return true;
        }

        return false;
    }

    public void printCustomers() {

        for(Customer customer : customers) {
            System.out.println("Customer: " + customer.getName());
            customer.printTransactions();
            System.out.println();
        }
    }
}
