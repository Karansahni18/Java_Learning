import java.util.function.*;

public class Main {

    static void process(Function<String, Integer> function) {
        System.out.println("Function result: " + function.apply("Java"));
    }

    static void process(ToIntFunction<String> function) {
        System.out.println("ToIntFunction result: " + function.applyAsInt("Java"));
    }

    public static void main(String[] args) {

        // 1. Explain why this is ambiguous:
        // process(s -> s.length());

        // 2. Make the program compile by explicitly selecting
        process((Function<String, Integer>) s -> s.length());

        // 3. Make the program compile again by explicitly selecting
        process((ToIntFunction<String>) s -> s.length());

        // 4. Create these variables:
        //    Function<String, Integer> f
        //    ToIntFunction<String> t
        Function<String, Integer> f = (s) -> s.length();
        ToIntFunction<String> t = (s) -> s.length();
        //
        //    Both should calculate String length.

        // 5. Print the results of both.
        System.out.println("Variable f result: " + f.apply("Java"));
        System.out.println("Variable t result: " + t.applyAsInt("Java"));
    }
}