import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "  karan sahni  ",
                "  Rahul Sharma",
                "PRIYA SINGH  "
        );

        Function<String, String> trim = s -> s.trim();
        Function<String, String> upperCase = s -> s.toUpperCase();
        Function<String, Integer> length = s -> s.length();
        Function<Integer, String> description = i -> "Name length: " + i;

        Function<String, String> pipeline1 = trim.andThen(upperCase)
                .andThen(length).andThen(description);

        Function<String, String> pipeline2 = description.compose(length).
                compose(upperCase).compose(trim);

        for(String name : names) {

            System.out.println(pipeline1.apply(name));
            System.out.println(pipeline2.apply(name));

            System.out.println();
        }

        Function<String, String> reverse = s -> new StringBuilder(s).
                reverse().toString();

        Function<String, String> pipeline3 = trim.andThen(upperCase).andThen(reverse)
                .andThen(length).andThen(description);

        for(String name : names) {
            System.out.println(pipeline3.apply(name));
            System.out.println();
        }
    }
}
