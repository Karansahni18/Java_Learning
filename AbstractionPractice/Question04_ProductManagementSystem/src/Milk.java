public class Milk extends Grocery{


    public Milk(String name, double basePrice, int numberOfItems, int expiryDays) {
        super(name, basePrice, numberOfItems, expiryDays);
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * 0.95;
    }
}
