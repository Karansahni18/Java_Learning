import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(
                List.of(10, 15, 20, 25, 30, 35, 40)
        );

        ListIterator<Integer> iterator = numbers.listIterator();

        while(iterator.hasNext()){

            int number = iterator.next();

            if(number % 10 == 0) {
                iterator.remove();
            } else if(number % 5 == 0) {
                iterator.set(number * 2);
            }
        }
        System.out.println(numbers);
    }
}
