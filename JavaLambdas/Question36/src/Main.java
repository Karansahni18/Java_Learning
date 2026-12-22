import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        int multiplier = 10;
        Function<Integer, Integer> multiply = value -> value * multiplier;

        System.out.println("Part A Result: " + multiply.apply(5));

//        int badMultiplier = 10;
//        badMultiplier++; // Reassignment violates effectively final
//        Function<Integer, Integer> failMultiply = value -> value * badMultiplier;

        Runnable r1 = () -> System.out.println("Hello");
        Runnable r2 = () -> System.out.println("Hello");

        System.out.println("r1 == r2: " + (r1 == r2));
        System.out.println("r1.equals(r2): " + r1.equals(r2));

        Runnable r3 = r1;
        System.out.println("r1 == r3: " + (r1 == r3));
        System.out.println("r1.equals(r3): " + r1.equals(r3));


        Runnable a = () -> System.out.println("Hello");
        int x = 10;
        Runnable b = () -> System.out.println(x);

    }
}
