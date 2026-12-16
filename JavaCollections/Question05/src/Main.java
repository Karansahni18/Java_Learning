import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>();

        for(int i = 1; i <= 100_000; i++) {
            numbers.add(i);
        }

//        for (int i = 0; i < numbers.size(); i++) {
//            if (numbers.get(i) % 2 == 0) {
//                numbers.remove(i);
//            }
//        }

//        ListIterator<Integer> iterator = numbers.listIterator();
//        while(iterator.hasNext()) {
//            Integer number = iterator.next();
//            if(number % 2 == 0) {
//                iterator.remove();
//            }
//        }

        numbers.removeIf(n -> n % 2 == 0);
//        System.out.println(numbers);
    }
}
