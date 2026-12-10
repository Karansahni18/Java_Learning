public class Main {

    public static void main(String[] args) {

        Laptop laptop1 = new Laptop();

        laptop1.displayLaptop();

        System.out.println();

        Laptop laptop2 = new Laptop("Dell");

        laptop2.displayLaptop();

        System.out.println();

        Laptop laptop3 = new Laptop("Apple", "MacBook Pro", 185000);

        laptop3.displayLaptop();
    }
}