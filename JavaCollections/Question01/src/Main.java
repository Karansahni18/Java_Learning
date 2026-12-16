import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>(List.of(
                "Karan",
                "Riya",
                "Karan",
                "Aman",
                "Priya"
        ));

        analyze(names);
    }

    public static void analyze(Collection<String> collection) {

        System.out.println("Runtime implementation class: " + collection.
                getClass().getSimpleName());

        System.out.println("Number of Elements: " + collection.size());

        System.out.println("Karan Exists: " + collection.contains("Karan"));

        Iterator<String> iterator = collection.iterator();

        while(iterator.hasNext()) {
            String name = iterator.next();
            if("Karan".equals(name)) {
                System.out.println("Removed : " + name);
                iterator.remove();
            }
        }
        System.out.println("Karan Exists: " + collection.contains("Karan"));
        System.out.println("Final Collection: " + collection);
    }
}
