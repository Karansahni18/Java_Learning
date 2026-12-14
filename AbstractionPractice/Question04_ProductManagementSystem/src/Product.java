public abstract class Product {

    private final String name;

    private final double basePrice;

    private int numberOfItems;

    public Product(String name, double basePrice , int numberOfItems) {
        this.name = name;
        this.basePrice = basePrice;
        this.numberOfItems = numberOfItems;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getNumberOfItems() {
        return numberOfItems;
    }

    public void displayInfo() {

        System.out.println("Product : " + getName());
        System.out.printf("Base Price : %.2f%n" , getBasePrice());
    }

    public abstract double calculateFinalPrice();

    public final void printReceipt() {

        displayInfo();
        System.out.printf("Final Price : %.2f%n" , calculateFinalPrice());
    }

    public double totalInventoryValue() {
        return calculateFinalPrice() * getNumberOfItems();
    }
}
