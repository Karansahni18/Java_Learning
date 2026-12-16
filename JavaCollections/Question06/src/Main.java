import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        optimize(numbers);
    }

    public static void optimize(List<Integer> numbers) {

        if(numbers == null || numbers.isEmpty()){
            System.out.println("Empty List");
            return;
        }

        numbers.removeIf(n -> n < 0);

        Set<Integer> set = new LinkedHashSet<>(numbers);

        numbers.clear();
        numbers.addAll(set);

        Collections.sort(numbers);

        System.out.println("Maximum: " + numbers.getLast());
        System.out.println("Minimum: " + numbers.getFirst());

        double median;
        int size = numbers.size();

        if(numbers.size() % 2 == 0) {
            median = (numbers.get((size / 2) - 1) + numbers.get(size / 2))/2.0;
        } else {
            median = numbers.get((size / 2));
        }

        System.out.println("Median: " + median);
    }
}
