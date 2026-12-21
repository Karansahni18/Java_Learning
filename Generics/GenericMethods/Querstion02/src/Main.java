public class Main {

    public static void main(String[] args) {

        GenericMethods.printPair("Karan", 23);
        GenericMethods.printPair(100, 99.99);
        GenericMethods.printPair(new Dog("Bruno"), "Dog");

        String name = GenericMethods.getFirst("Karan", 23);

        Integer number = GenericMethods.getFirst(100, "Hello");

        String second = GenericMethods.getSecond(100, "Hello");

        Double value = GenericMethods.getSecond("Price", 99.99);

        String result1 = GenericMethods.getFirst("Hello", 100);
//        String result2 = GenericMethods.getFirst(100, "Hello");
    }
}
