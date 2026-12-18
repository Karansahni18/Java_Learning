import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<String> labels = Arrays.asList(
                " Deposit ",
                "deposit",
                "WITHDRAWAL",
                null,
                " Withdrawal ",
                "  ",
                "DEPOSIT"
        );

        System.out.println(countOccurrences(labels));
    }

    public static String canonicalLabel(String raw) {
        if (raw == null || raw.isBlank()) return null;

        return raw.strip().toLowerCase(Locale.ROOT);
    }

    public static Map<String,Integer> countOccurrences(List<String> labels) {



        Map<String,Integer> map = new HashMap<>();

        if(labels == null) return map;
        for (String label : labels) {
            String canonical = canonicalLabel(label);

            if (canonical != null) {
                map.put(canonical, map.getOrDefault(canonical, 0) + 1);
            }
        }
        return map;
    }
}
