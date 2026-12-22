import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> transactions = new ArrayList<>(Arrays.asList(
                "  payment  ",
                "REFUND",
                "   ",
                "  salary ",
                "cancelled",
                "  PAYMENT  ",
                ""
        ));

        transactions.removeIf(t -> t == null ||
                t.trim().equalsIgnoreCase("cancelled")
        || t.isBlank());
//        transactions.forEach(System.out::println);
        transactions.replaceAll(t -> t.trim().toUpperCase());
        transactions.forEach(System.out::println);
    }
}
