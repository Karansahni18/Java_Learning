import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10,15,20,25,30,35,40);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .forEach(System.out::println);
    }
}
