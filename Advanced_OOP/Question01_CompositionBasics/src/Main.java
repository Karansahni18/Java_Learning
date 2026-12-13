public class Main {

    public static void main(String[] args) {

        Engine engine = new Engine("Petrol", 180);

        Car car = new Car("Toyota", "Supra", engine);

        car.displayCar();

        System.out.println();

        car.startCar();
    }
}