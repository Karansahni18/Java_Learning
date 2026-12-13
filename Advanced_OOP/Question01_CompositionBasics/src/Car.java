public class Car {

    private String brand;
    private String model;
    private Engine engine;

    public Car(String brand, String model, Engine engine) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
    }

    public void startCar() {
        System.out.println("Starting Car...");
        engine.startEngine();
    }

    public void displayCar() {
        System.out.println("========== " + getClass().getSimpleName() + " ==========");
        System.out.println("Brand       : " + brand);
        System.out.println("Model       : " + model);

        engine.displayEngine();
        System.out.println("=========================");
    }
}
