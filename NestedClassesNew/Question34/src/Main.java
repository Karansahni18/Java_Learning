public class Main {

    public static void main(String[] args) {

        Garage.Car car = new Garage.Car();

        Vehicle vehicle = car;

        System.out.println(vehicle.brand);
        vehicle.start();
    }
}
class Vehicle {

    protected String brand = "Toyota";

    void start() {
        System.out.println("Vehicle starting");
    }
}

class Garage {

    static class Car extends Vehicle {

        @Override
        void start() {
            System.out.println("Car starting");
            super.start();
        }
    }


}