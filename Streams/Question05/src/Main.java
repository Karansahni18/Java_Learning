import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {


        Stream.iterate(3, n -> n * 2)
                .limit(7)
                .forEach(System.out::println);

        Stream.generate(() -> "Java")
                .map(String::toUpperCase)
                .limit(5)
                .forEach(System.out::println);

        int sum1 = IntStream
                .rangeClosed(1,100)
                .sum();
        System.out.println(sum1);


        var sum = IntStream
                .rangeClosed(1,100)
                .summaryStatistics();
        System.out.println(sum);
    }
}
