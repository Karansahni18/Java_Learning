public class Computer {

    private String brand;
    private Monitor monitor;
    private Keyboard keyboard;

    public Computer(String brand, Monitor monitor, Keyboard keyboard) {
        this.brand = brand;
        this.monitor = monitor;
        this.keyboard = keyboard;
    }

    public void startComputer() {

        System.out.println("Starting Computer");
        System.out.println("Monitor Ready.");
        System.out.println("Keyboard Ready.");
    }

    public void displayComputer() {

        System.out.println("========== " + getClass().getSimpleName() + " ==========");
        System.out.println("Brand : " + brand);
        System.out.println();
        monitor.displayMonitor();
        System.out.println();
        keyboard.displayKeyboard();
        System.out.println("==============================");

    }
}
