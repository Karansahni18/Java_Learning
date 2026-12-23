import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(
                List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        );

        List<Integer> list1 = new ArrayList<>(
                List.of(-1,-2,-3,-45,-6,-6)
        );

        List<Integer> list2 = new ArrayList<>(
                List.of(2,4,-6,3,6,-9,7)
        );

        int result = list.stream()
                .filter(n -> n > 0)
                .reduce(1, (a, b) -> a * b);

        int result1 = list1.stream()
                .filter(n -> n > 0)
                .reduce(1, (a, b) -> a * b);

        int result2 = list2.stream()
                .filter(n -> n > 0)
                .reduce(1, (a, b) -> a * b);

        System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);
    }
}
