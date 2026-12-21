public class Main {

    public static void main(String[] args) {

        GenericBox<String> stringBox =
                new GenericBox<>("Hello");

        GenericBox<Integer> integerBox =
                new GenericBox<>(100);

        GenericBox<Double> doubleBox =
                new GenericBox<>(99.99);

        System.out.println("String Box:");
        stringBox.printValue();

        System.out.println();

        System.out.println("Integer Box:");
        integerBox.printValue();

        System.out.println();

        System.out.println("Double Box:");
        doubleBox.printValue();
    }
}