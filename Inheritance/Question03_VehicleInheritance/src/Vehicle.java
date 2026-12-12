public class Vehicle {

    private String brand;
    private int speed;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void start() {
        System.out.println("Starting " + getClass().getSimpleName());
    }

    public void stop() {
        System.out.println("Stopping " + getClass().getSimpleName());
    }

    public void displayInfo() {

        System.out.println("Brand : " + brand);
        System.out.println("Speed : " + speed + " km/h");
    }
}
