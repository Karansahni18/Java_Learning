public class Main {

    public static void main(String[] args) {

        Operation addition = (a,b) -> a + b;
        Operation multiplication = (a,b) -> a * b;
        Operation maximum = (a,b) -> Math.max(a,b);

        System.out.println("Addition: " + calculate(10, 20, addition));
        System.out.println("Maximum: " + calculate(10, 20, maximum));
        System.out.println("Multiplication: " + calculate(10, 20, multiplication));

    }

    public static int calculate(int a, int b, Operation operation) {

       return operation.apply(a,b);
    }
}

@FunctionalInterface
interface Operation {
    int apply(int a, int b);
}