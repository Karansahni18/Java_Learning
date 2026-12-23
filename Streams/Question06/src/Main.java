import java.util.Arrays;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        int[] prices = {120, 250, 80, 400, 150};

        int sum = Arrays.stream(prices).sum();
        System.out.println(sum);

        double average = Arrays.stream(prices)
                .average()
                .orElse(0);
        System.out.println(average);

        long count = Arrays.stream(prices).count();
        System.out.println(count);

        long count1 =  Stream.of(prices).count();
        System.out.println(count1);

        Stream.of(prices)
                .forEach(array -> System.out.println(Arrays.toString(array)));
    }
}
