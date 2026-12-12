public class Main {

    public static void main(String[] args) {

        Vehicle vehicle1 = new Car("Toyota", 1500, 4);
        Vehicle vehicle2 = new Motorcycle("Yamaha", 700, true);

        vehicle1.displayInfo();
        System.out.printf("Rental Cost : %.2f%n",
                vehicle1.calculateRentalCost());

        System.out.println();

        vehicle2.displayInfo();
        System.out.printf("Rental Cost : %.2f%n",
                vehicle2.calculateRentalCost());

        Vehicle vehicle = new Motorcycle(
                "Yamaha",
                700,
                true);

        System.out.println(vehicle.getClass().getSimpleName());
    }
}