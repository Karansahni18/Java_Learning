import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>(
                List.of("A", "B", "C", "D", "E")
        );

        ListIterator<String> iterator = names.listIterator();

        while (iterator.hasNext()) {
            String name = iterator.next();
            if(name.equals("C")) {
                iterator.set("CENTER");
                iterator.add("X");
            }
        }

        System.out.println(names);

        while(iterator.hasPrevious()) {
            String name = iterator.previous();
            System.out.println(name);
        }
    }
}
