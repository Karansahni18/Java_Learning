import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> amounts = new ArrayList<>(
                List.of(450, 200, 450, 100, 900, 200, 750, 100)
        );

        System.out.println(amounts);
//        processAmounts(amounts);

        System.out.println(processAmounts(amounts));
        System.out.println(amounts);

        

    }

    public static List<Integer> processAmounts(List<Integer> amounts) {

        List<Integer> copy = new ArrayList<>(amounts);
        Collections.sort(copy);
        System.out.println(copy);

        Set<Integer> set = new LinkedHashSet<>(copy);
        System.out.println(set);

        List<Integer> result = new ArrayList<>(set);

        Collections.reverse(result);

        return result;

    }
}
