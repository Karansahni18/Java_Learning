public class Electronics extends Product{

    private int warrantyYears;

    public Electronics(String name, double price, int warrantyYears) {
        super(name, price);
        this.warrantyYears = warrantyYears;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Warranty years : " + warrantyYears);
    }

    @Override
    public double calculateFinalPrice() {

        double price = super.calculateFinalPrice();
        return price + (price * 0.05);
    }
}
