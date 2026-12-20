public class Main {

    public static void main(String[] args) {

        Car car = new Car();

        Car.Engine engine = new Car.Engine(car);

        engine.display();
    }
}

class Car {

    private String model = "BMW M4";
    private static String manufacturer = "BMW";

    static class Engine {

        private Car car;

        public Engine(Car car) {

            this.car = car;

        }

        void display() {

            System.out.println("Manufacturer: " + manufacturer);
            System.out.println("Model: " + car.model);
        }
    }
}