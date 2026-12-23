import java.util.Arrays;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        int[] values = {12,7,20,5,30,14,9};

        Arrays.stream(values)
                .filter(n -> n > 10)
                .map(n -> n * 2)
                .forEach(System.out::println);

        Stream.of("Karan","Rahul","Ayush","Jalaj")
                .filter(s -> s.length() > 4)
                .forEach(System.out::println);

        long count = Stream.empty().count();
        System.out.println(count);
    }
}
