public class Main {

    public static void main(String[] args) {

        Car car = new Car("Toyota", 1500, 4);

        Motorcycle bike = new Motorcycle("Yamaha", 700, true);

        car.displayInfo();
        System.out.printf("Rental Cost       : %.2f%n", car.calculateRentalCost());

        System.out.println();

        bike.displayInfo();
        System.out.printf("Rental Cost       : %.2f%n", bike.calculateRentalCost());
    }
}