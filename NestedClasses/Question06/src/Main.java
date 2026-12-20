public class Main {

    public static void main(String[] args) {

        Car car = new Car("BMW");

        Car.Engine engine = car.new Engine();

        engine.printStatus();

        engine.start();
        engine.printStatus();

        engine.stop();
        engine.printStatus();
    }
}

class Car {

    private String model;
    private boolean engineRunning;

    Car(String model) {
        this.model = model;
        this.engineRunning = false;
    }

    class Engine {

        void start() {

            engineRunning = true;
        }

        void stop() {
            engineRunning = false;
        }

        void printStatus() {

            System.out.println(model + " engine is " +
                    (engineRunning ? "ON" : "OFF"));
        }
    }
}
