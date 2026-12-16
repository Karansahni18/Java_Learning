import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        LinkedList<Integer> numbers =
                new LinkedList<>(List.of(10, 20, 30, 40, 50));

        numbers.add(2,25);
        System.out.println(numbers);
    }
}
