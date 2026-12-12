public class Car extends Vehicle {

    private int seats;

    public Car(String brand, double baseRentalPrice, int seats) {
        super(brand, baseRentalPrice);
        this.seats = seats;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Seats             : " + seats);
    }

    @Override
    public double calculateRentalCost() {
        return super.calculateRentalCost() + 300;
    }
}
