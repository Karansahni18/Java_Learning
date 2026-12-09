public class Main {

    public static void main(String[] args) {

        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.model = "Fortuner";
        car1.year = 2023;
        car1.price = 4500000;
        car1.isStarted = true;
        car1.displayCarInfo();
        car1.startCar();

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.model = "M5";
        car2.year = 2024;
        car2.price = 12500000;
        car2.isStarted = false;
        car2.displayCarInfo();
        car2.stopCar();
    }
}
