public class Main {

    public static void main(String[] args) {

        Computer computer = new Computer();

        Computer.Info info = new Computer.Info();

        info.printManufacturer();
        info.printModel(computer);
    }
}