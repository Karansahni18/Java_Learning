public class Product {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void displayProduct() {
        System.out.println("Name   : " + name);
        System.out.printf("Price  : %.2f%n" , price);
    }

    public double calculateFinalPrice() {

        return price;
    }
}
