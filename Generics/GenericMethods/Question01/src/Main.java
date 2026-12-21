import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        GenericMethods.print("Hello");
        GenericMethods.print(100);
        GenericMethods.print(99.99);

        List<String> names = new ArrayList<>();
        names.add("Karan");
        names.add("Ayush");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);

        System.out.println(GenericMethods.getFirst(names));
        System.out.println(GenericMethods.getFirst(numbers));

        System.out.println(GenericMethods.max(10, 50));
        System.out.println(GenericMethods.max("Apple", "Banana"));

        GenericMethods.swap(names, 0, 1);
        GenericMethods.swap(numbers, 0, 1);

        GenericMethods.print(names);
        GenericMethods.print(numbers);
    }
}
