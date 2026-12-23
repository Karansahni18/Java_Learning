import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> responseTimes =
                List.of(120, 135, 160, 190, 250, 140, 130, 110);

        List<Integer> takeWhile = responseTimes.stream()
                .takeWhile(r -> r < 200)
                .toList();

        List<Integer> filter = responseTimes.stream()
                .filter(r -> r < 200)
                .toList();

        System.out.println(takeWhile);
        System.out.println(filter);
    }
}
