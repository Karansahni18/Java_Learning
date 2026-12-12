public class Clothing extends Product{

    private double discountPercentage;

    public Clothing(String name, double price, double discountPercentage) {
        super(name, price);
        this.discountPercentage = discountPercentage;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.printf("Discount : %.2f%n", discountPercentage);
    }

    @Override
    public double calculateFinalPrice() {
        double price = super.calculateFinalPrice();
        return price - (price * (discountPercentage/100));
    }
}
