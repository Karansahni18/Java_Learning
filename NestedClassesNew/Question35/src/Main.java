public class Main {

    public static void main(String[] args) {

        Computer.USB mouse = new Mouse();

        mouse.connect();

        Mouse mouse2 = new Mouse();
        mouse2.connect();

//        Computer.USB mouse3 = new Computer.USB() {

//        }

    }
}
class Computer {

    interface USB {
        void connect();
    }
}

class Mouse implements Computer.USB {

    @Override
    public void connect() {
        System.out.println("Mouse connected");
    }
}