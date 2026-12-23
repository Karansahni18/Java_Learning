import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> amounts = List.of(
                120, 450, 800, 1200, 1500, 2000, 2500, 3000
        );

        amounts.stream()
                .filter(a -> a >= 1000)
                .skip(((2 - 1) * 2))
                .limit(2)
                .forEach(System.out::println);
    }
}
