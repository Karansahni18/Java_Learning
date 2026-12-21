import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Karan");
        names.add("Alex");

        List rawList = names;

        rawList.add(100);

        System.out.println("Contents:");

        for (Object value : names) {
            System.out.println(
                    value + " -> "
                            + value.getClass().getSimpleName()
            );
        }

        System.out.println();

        System.out.println("Reading index 0:");

        String first = names.get(0);

        System.out.println(first);

        System.out.println();

        System.out.println("Reading index 2:");

//        String third = names.get(2);

//        System.out.println(third);
    }
}