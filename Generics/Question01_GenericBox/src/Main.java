public class Main {

    public static void main(String[] args) {

        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> integerBox = new Box<>(100);
        Box<Double> doubleBox = new Box<>(99.99);

        System.out.println(stringBox.getValue());
        System.out.println(integerBox.getValue());
        System.out.println(doubleBox.getValue());

        stringBox.setValue("World");
        integerBox.setValue(200);
        doubleBox.setValue(50.5);

        System.out.println(stringBox.getValue());
        System.out.println(integerBox.getValue());
        System.out.println(doubleBox.getValue());
    }
}
