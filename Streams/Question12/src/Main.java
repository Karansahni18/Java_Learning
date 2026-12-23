import java.util.List;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        List<Integer> list = Stream.iterate(1, i -> i + 1)
                .filter(i -> i % 2 == 0)
                .map(i -> i * i)
                .limit(5)
                .toList();

        System.out.println(list);

        boolean divisibleBy17 = Stream.iterate(1, n -> n + 1)
                .anyMatch(n -> n % 17 == 0);

        System.out.println(divisibleBy17);
    }
}
