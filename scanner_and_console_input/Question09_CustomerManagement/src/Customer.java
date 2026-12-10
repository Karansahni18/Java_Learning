public class Customer {

    private String name;
    private String email;
    private double creditLimit;

    public Customer() {
        this("Unknown", "Unknown", 0.0);
        System.out.println("Default constructor called.");
    }

    public Customer(String name, String email) {
        this(name , email , 1000.0);
        System.out.println("Two-parameter constructor called.");
    }

    public Customer(String name, String email, double creditLimit) {

        this.name = (name == null || name.isBlank())
                ? "Unknown"
                : name;

        this.email = (email == null || email.isBlank())
                ? "Unknown"
                : email;

        this.creditLimit = Math.max(0, creditLimit);

        System.out.println("Three-parameter constructor called.");
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid deposit amount.");
        } else {
            creditLimit += amount;
            System.out.println("Deposit successful");
        }
    }

    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if(amount > creditLimit) {
            System.out.println("Insufficient credit.");
        } else {
            creditLimit -= amount;
            System.out.println("Withdrawal successful");
        }
    }

    public void displayCustomer() {
        System.out.println("========== Customer ==========");
        System.out.println("Name         : " + name);
        System.out.println("Email        : " + email);
        System.out.printf("Credit Limit : %.2f%n", creditLimit);
        System.out.println("==============================");
    }
}
