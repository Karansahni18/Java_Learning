import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> original =
                new ArrayList<>(List.of("A", "B", "C", "D", "E"));

        List<String> view = original.subList(1, 4);

        System.out.println(original);
        System.out.println(view);

        view.set(0,"X");
        System.out.println(view);
        System.out.println(original);

        original.add("F");
        System.out.println(original);
//        System.out.println(view);

        try {
            // Note: Structural changes to the backing list outside the view invalidate the view
            System.out.println("Attempting to access view after structural change to original...");
            System.out.println("View content: " + view);
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException as expected!");
        }

        List<String> immutable =
                List.of("X", "Y", "Z");

        try {
            immutable.add("A");
        } catch (UnsupportedOperationException e) {
            System.out.println("Caught UnsupportedOperationException as expected!");
        }

        List<String> mutable =
                new ArrayList<>(List.of("P", "Q", "R"));

        List<String> unmodifiable =
                Collections.unmodifiableList(mutable);

        try {
            mutable.add("S");
            System.out.println("Successfully added in mutable list");
            unmodifiable.add("S");
            System.out.println("Successfully added unmodifiable in mutable list");
        } catch (UnsupportedOperationException e) {
            System.out.println("Caught UnsupportedOperationException as expected! on unmodifiable");
        }

        System.out.println("Mutable list: " + mutable);
        System.out.println("Unmodifiable view reflects change: " + unmodifiable);

    }
}
