import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> source = new ArrayList<>(
                List.of("Java", "Python", "JavaScript")
        );

        System.out.println(source);
        System.out.println(createReadOnlyView(source));

        List<String> source2 = createReadOnlyView(source);

//        source2.add("Java");
        source.add("Python");

        System.out.println(source);
        System.out.println(createReadOnlyView(source));
    }

    public static List<String> createReadOnlyView(List<String> source) {

        return Collections.unmodifiableList(source);
    }
}
