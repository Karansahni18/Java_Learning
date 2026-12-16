import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String name;
    private List<Branch> branches;

    public Bank(String name) {
        this.name = name;
        branches = new ArrayList<>();
    }

    public boolean addBranch(String branchName) {

        Branch branch = findBranch(branchName);

        if(branch != null) return false;

        branches.add(new Branch(branchName));
        return true;
    }

    public Branch findBranch(String branchName) {

        for(Branch branch : branches) {
            if(branch.getName().equals(branchName)) {
                return branch;
            }
        }

        return null;
    }

    public boolean addCustomer(String branchName , String customerName ,
                               double initialTransaction) {
        Branch branch = findBranch(branchName);

        if(branch == null) return false;

//        branch.addCustomer(customerName , initialTransaction);
//        return true;

        return branch.addCustomer(customerName, initialTransaction);
    }

    public boolean addCustomerTransaction(String branchName , String customerName,
                                          double amount) {
        Branch branch = findBranch(branchName);
        if(branch == null) return false;

//        branch.addCustomerTransaction(customerName , amount);
//        return true;

        return branch.addCustomerTransaction(customerName, amount);
    }

    public void listCustomers(String branchName) {

        Branch branch = findBranch(branchName);

        if(branch != null) {

            System.out.println("Branch : " + branch.getName());
            branch.printCustomers();

        } else {
            System.out.println("Branch not found");
        }
    }

    public String getName() {
        return name;
    }
}
