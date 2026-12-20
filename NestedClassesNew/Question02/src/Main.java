public class Main {

    public static void main(String[] args) {

        Car car = new Car("BMW M4");

        Car.Engine engine = car.new Engine();

        engine.displayCarModel();
    }
}

class Car {

    private String model;

    public Car(String model) {
        this.model = model;
    }

    class Engine {

        void displayCarModel() {

            System.out.printf("Car model: %s%n", model);
        }
    }
}
