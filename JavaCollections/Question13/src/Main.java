import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<String> transactions = List.of(
                "PAYMENT",
                "REFUND",
                "PAYMENT",
                "TRANSFER",
                "PAYMENT",
                "REFUND",
                "WITHDRAW",
                "TRANSFER",
                "PAYMENT"
        );

        Map<String, Integer> frequency = new HashMap<>();

        for(String transaction : transactions) {
//            if(frequency.containsKey(transaction)) {
//                frequency.put(transaction, frequency.get(transaction) + 1);
//            } else {
//                frequency.put(transaction, 1);
//            }
            frequency.put(transaction, frequency.getOrDefault(transaction, 0) + 1);
        }

        for(var entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        String mostFrequent = null;
        int maxFrequency = -1;

        for(String t : transactions) {
            int freq = frequency.get(t);
            if(freq > maxFrequency) {
                maxFrequency = freq;
                mostFrequent = t;
            }
        }

        System.out.println("\nMost Frequent Transaction: " + mostFrequent +
                " (" + maxFrequency + " times)");
    }
}
