import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Function<Integer, Integer> f1 = x -> MathOperations.square(x);
        Function<Integer, Integer> f2 = MathOperations::square;

        Function<Integer, Integer> f3 = x -> MathOperations.cube(x);
        Function<Integer, Integer> f4 = MathOperations::cube;

        System.out.println(f1.apply(5));
        System.out.println(f2.apply(5));
        System.out.println(f3.apply(5));
        System.out.println(f4.apply(5));
    }
}

class MathOperations {

    public static int square(int x) {
        return x * x;
    }

    public static int cube(int x) {

        return square(x) * x;
    }
}