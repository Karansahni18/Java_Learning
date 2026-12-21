import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Karan");
        names.add("Alex");

        List rawList = names;

        rawList.add(100);
        rawList.add(99.99);

        System.out.println("List contents:");

        for (Object value : names) {
            System.out.println(value
                    + " -> "
                    + value.getClass().getSimpleName());
        }

        System.out.println();

        String first = names.get(0);

        System.out.println("First name: " + first);

        // Uncomment this line after predicting what happens:
//         String third = names.get(2);
//         System.out.println(third);
    }
}