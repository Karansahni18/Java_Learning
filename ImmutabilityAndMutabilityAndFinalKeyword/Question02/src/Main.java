import java.util.ArrayList;
import java.util.List;

public class Main {

    static void modify(List<String> first, List<String> second) {
        first.add("X");

        second = new ArrayList<>(List.of("Y", "Z"));
        second.add("W");

        first = second;
        first.add("Q");
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("A", "B"));
        List<String> alias = names;

        modify(names, alias);

        System.out.println(names);
        System.out.println(alias);
        System.out.println(names == alias);
    }
}