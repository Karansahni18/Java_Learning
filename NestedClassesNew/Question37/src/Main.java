public class Main {

    public static void main(String[] args) {

        Device.Advanced device = new SmartPhone();
        device.start();
        device.configure();
    }
}
interface Device {

    interface Basic {
        void start();
    }

    interface Advanced extends Basic {
        void configure();
    }
}

class SmartPhone implements Device.Advanced {


    @Override
    public void configure() {
        System.out.println("Device configured");
    }

    @Override
    public void start() {

        System.out.println("Device started");
    }
}