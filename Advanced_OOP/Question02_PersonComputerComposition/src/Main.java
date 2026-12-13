public class Main {

    public static void main(String[] args) {

        Monitor monitor =
                new Monitor("LG", 27);

        Keyboard keyboard =
                new Keyboard("Mechanical");

        Computer computer =
                new Computer(
                        "ASUS",
                        monitor,
                        keyboard);

        computer.displayComputer();

        System.out.println();

        computer.startComputer();
    }
}