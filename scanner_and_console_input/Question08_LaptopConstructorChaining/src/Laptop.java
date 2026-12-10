public class Laptop {

    private String brand;
    private String model;
    private double price;

    public Laptop() {

        this("Unknown", "Unknown", 0.0);
        System.out.println("Default constructor called.");
    }

    public Laptop(String brand) {
        this(brand,"Unknown",0.0);
        System.out.println("One-parameter constructor called.");
    }

    public Laptop(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        System.out.println("Three-parameter constructor called.");
    }

    public void displayLaptop() {
        System.out.println("========== Laptop ==========");
        System.out.println("Brand  : " + brand);
        System.out.println("Model  : " + model);
        System.out.printf("Price  : %.2f%n", price);
        System.out.println("============================");
    }
}
