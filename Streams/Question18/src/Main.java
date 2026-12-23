import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(2, 3, 4);

        int result = numbers.parallelStream()
                .reduce(1, (a, b) -> a * b, (a, b) -> a * b);

        System.out.println(result);
    }
}
