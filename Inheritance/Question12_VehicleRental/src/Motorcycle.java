public class Motorcycle extends Vehicle {

    private boolean helmetIncluded;

    public Motorcycle(String brand, double baseRentalPrice, boolean helmetIncluded) {
        super(brand, baseRentalPrice);
        this.helmetIncluded = helmetIncluded;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Helmet Included   : " + helmetIncluded);
    }

    @Override
    public double calculateRentalCost() {
        return super.calculateRentalCost() +
                (helmetIncluded ? 100 : 0);
    }
}
