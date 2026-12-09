public class Car {

    String brand;
    String model;
    int year;
    double price;
    boolean isStarted;

    void startCar() {


            if (!isStarted) {
                isStarted = true;
                System.out.println("Car started.");
            } else {
                System.out.println("Car is already running.");
            }

    }

    void stopCar() {
        if(!isStarted) {
            System.out.println("Car stopped.");
        }
    }

    void displayCarInfo() {
        System.out.println("============ Car ============");
        System.out.printf("Brand   : %s%n", brand);
        System.out.printf("Model   : %s%n", model);
        System.out.printf("Year    : %d%n", year);
        System.out.printf("Price   : %.2f%n", price);
        System.out.printf("Started : %b%n", isStarted);
        System.out.println("=============================");
    }
}
