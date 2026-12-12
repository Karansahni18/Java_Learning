public class Main {

    public static void main(String[] args) {

        Car car = new Car();
        car.setBrand("Toyota");
        car.setSpeed(120);

        Bike bike = new Bike();
        bike.setBrand("Yamaha");
        bike.setSpeed(90);

        car.start();
        car.accelerate();
        car.stop();

        System.out.println();

        bike.start();
        bike.accelerate();
        bike.stop();

        System.out.println();

        car.displayInfo();

        System.out.println();

        bike.displayInfo();
    }
}