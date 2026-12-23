import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        Stream<Integer> stream = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10);


        List<Integer> result = stream.collect(Collectors.toList());
        System.out.println(result);

//        stream.forEach(System.out::println);

//        stream.reduce(0, Integer::sum);
    }
}
