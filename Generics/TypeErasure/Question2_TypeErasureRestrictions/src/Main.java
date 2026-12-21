public class Main {

    public static void main(String[] args) {

        TypeChecker<String> checker =
                new TypeChecker<>(String.class);

        System.out.println(
                checker.isCorrectType("Hello")
        );

        System.out.println(
                checker.isCorrectType(100)
        );

        System.out.println();

        String[] names = {"Karan", "Alex", "John"};

        ArrayDemo<String> demo =
                new ArrayDemo<>();

        demo.printArray(names);
    }
}