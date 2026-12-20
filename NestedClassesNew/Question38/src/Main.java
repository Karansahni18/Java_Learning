public class Main {

    public static void main(String[] args) {

        Computer.USB mouse = new Computer.USB() {
            @Override
            public void connect() {
                System.out.println("USB connected");
            }
        };

        mouse.connect();
    }
}
class Computer {

    interface USB {
        void connect();
    }
}