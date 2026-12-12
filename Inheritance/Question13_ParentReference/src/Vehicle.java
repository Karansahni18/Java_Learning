public class Vehicle {

    private String brand;
    private double baseRentalPrice;

    public Vehicle(String brand, double baseRentalPrice) {
        this.brand = brand;
        this.baseRentalPrice = baseRentalPrice;
    }

    public void displayInfo() {
        System.out.println("Brand             : " + brand);
        System.out.printf("Base Rental Price : %.2f%n" , baseRentalPrice);
    }

    public double calculateRentalCost() {
        return baseRentalPrice;
    }
}
