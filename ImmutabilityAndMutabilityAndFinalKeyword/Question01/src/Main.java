import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>(List.of(10, 20));
        List<Integer> b = a;

        b.add(30);

        List<Integer> c = new ArrayList<>(b);
        c.add(40);

        b = new ArrayList<>(List.of(99));

        a.add(50);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(a == c);
        System.out.println(a.equals(c));
    }
}