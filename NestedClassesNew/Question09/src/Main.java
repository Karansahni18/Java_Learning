public class Main {

    public static void main(String[] args) {

        Computer computer = new Computer("ASUS");

        Computer.Processor processor = computer.new Processor("Intel i7");

        processor.display();

    }
}

class Computer {

    private String brand;

    public Computer(String brand) {
        this.brand = brand;
    }

    class Processor {

        private String model;

        public Processor(String model) {
            this.model = model;
        }

        void display() {

            System.out.printf("Computer: %s%n", brand);
            System.out.printf("Processor: %s%n", model);
        }
    }
}
