public class Laptop extends Electronics{


    public Laptop(String name, double basePrice, int numberOfItems, int warrantyYears) {
        super(name, basePrice, numberOfItems, warrantyYears);
    }

    @Override
    public double calculateFinalPrice() {

        return getBasePrice() * 1.18;
    }
}
