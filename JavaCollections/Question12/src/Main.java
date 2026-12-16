import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> transactions = List.of(
                105, 101, 103, 105, 102, 101, 104, 103, 106, 102
        );

        System.out.println(transactions);
        System.out.println(processTransactions(transactions));
    }

    public static List<Integer> processTransactions(List<Integer> transactions) {

        Set<Integer> uniqueOccurrenceOrder = new LinkedHashSet<>(transactions);

        Set<Integer> uniqueSortedOrder = new TreeSet<>(
                Comparator.reverseOrder()
        );

        for(Integer id : uniqueOccurrenceOrder) {
            if(id > 102) {
                uniqueSortedOrder.add(id);
            }
        }

        return new ArrayList<>(uniqueSortedOrder);
    }
}
