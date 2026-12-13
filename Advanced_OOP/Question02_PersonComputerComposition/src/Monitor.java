public class Monitor {

    private String brand;
    private int screenSize;

    public Monitor(String brand, int screenSize) {
        this.brand = brand;
        this.screenSize = screenSize;
    }

    public void displayMonitor() {

        System.out.println("Brand       : " + brand);
        System.out.println("Screen Size : " + screenSize);
    }
}
