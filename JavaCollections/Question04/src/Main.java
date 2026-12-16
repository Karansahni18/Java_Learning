import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(
                List.of(10,20,30,40,50,60,70)
        );

        process(numbers);
    }

    public static void process(List<Integer> numbers) {

        System.out.println(numbers);

        numbers.removeIf(n -> n % 20 == 0);

//        Iterator<Integer> iterator = numbers.iterator();
//
//        while(iterator.hasNext()) {
//
//            int number = iterator.next();
//            if(number % 20 == 0) {
//                iterator.remove();
//            }
//        }

//        System.out.println(numbers);

        numbers.add(2,99);

        if(!numbers.isEmpty()) {
            numbers.set(numbers.size() - 1, 1000);
        }

        if(numbers.contains(50)) {
            System.out.println("50 exists in the list");
        } else {
            System.out.println("50 does not exists in the list");
        }

        System.out.println("Index of 70: " + numbers.indexOf(70));
        System.out.println("Final list: " + numbers);
    }
}
