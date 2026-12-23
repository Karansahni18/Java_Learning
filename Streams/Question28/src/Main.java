import java.util.*;
import java.util.stream.Collectors;

record Order(
        String orderId,
        String customerName,
        String category,
        String status,
        double amount,
        boolean paid,
        List<String> tags
) {}

record OrderSummary(
        long orderCount,
        double totalRevenue,
        double averageOrderValue
) {}

record OrderAnalyticsReport(
        long validOrderCount,
        OrderSummary successfulPaidSummary,
        List<String> uniqueTags,
        Map<String, Map<String, Long>> ordersByCategoryAndStatus
) {}

public class Main {

    public static void main(String[] args) {

        List<Order> orders1 = List.of(
                new Order("O101", "Alice", "Electronics",
                        "SUCCESS", 1200.0, true, List.of("tech", "premium")),

                new Order(" ", "Bob", "Clothing",
                        "SUCCESS", 500.0, true, List.of("fashion")),

                new Order("O103", "Charlie", "Books",
                        "PENDING", -100.0, false, List.of("education")),

                new Order("O104", "Diana", "Books",
                        "SUCCESS", 300.0, true, List.of("education"))
        );

//        System.out.println(getValidOrders(orders));

        List<Order> orders2 = List.of(
                new Order("O101", "Alice", "Electronics",
                        "SUCCESS", 1200.0, true,
                        List.of("Tech", "Premium")),

                new Order("O102", "Bob", "Books",
                        "success", 300.0, true,
                        List.of("EDUCATION", "Tech")),

                new Order("O103", "Charlie", "Clothing",
                        "SUCCESS", 500.0, false,
                        List.of("Fashion", "Premium")),

                new Order("O104", "Diana", "Books",
                        "PENDING", 200.0, true,
                        List.of("Education"))
        );

//        System.out.println(getUniqueTags(orders2));

//        System.out.println(summarizeSuccessfulPaidOrders(orders2));

        System.out.println("=== Stage 4: Category and Status Grouping Results ===");
        Map<String, Map<String, Long>> report = countOrdersByCategoryAndStatus(orders2);
        report.forEach((category, statusMap) -> {
            System.out.println(category + " -> " + statusMap);
        });

    }

    public static List<Order> getValidOrders(List<Order> orders) {

        if(orders == null) {
            return List.of();
        }


        return orders.stream()
                .filter(o -> o != null)
                .filter(o -> o.orderId() != null && !o.orderId().isBlank())
                .filter(o -> o.amount() >= 0 && Double.isFinite(o.amount()))
                .toList();
    }

    public static List<String> getUniqueTags(List<Order> orders) {

        List<Order> validOrders = getValidOrders(orders);
        if (validOrders.isEmpty()) {
            return Collections.emptyList();
        }

        return validOrders.stream()
                .filter(Order::paid)
                .filter(o -> "SUCCESS".equalsIgnoreCase(o.status()))
                .map(Order::tags)
                .filter(t -> t != null)
                .flatMap(List::stream)
                .filter(t -> t != null && !t.isBlank())
                .map(t -> t.toLowerCase(Locale.ROOT))
                .distinct()
                .sorted()
                .toList();




    }
    public static OrderSummary summarizeSuccessfulPaidOrders(
            List<Order> orders) {

        List<Order> validOrders = getValidOrders(orders);
        if (validOrders.isEmpty()) {
            return new OrderSummary(0,0,0);
        }

        DoubleSummaryStatistics stats = validOrders.stream()
                .filter(Order::paid)
                .filter(o -> "SUCCESS".equalsIgnoreCase(o.status()))
                .collect(Collectors.summarizingDouble(Order::amount));

        if (stats.getCount() == 0) {
            return new OrderSummary(0, 0.0, 0.0);
        }

        return new OrderSummary(
                stats.getCount(),
                stats.getSum(),
                stats.getAverage()
        );
    }

    public static Map<String, Map<String, Long>> countOrdersByCategoryAndStatus(
            List<Order> orders) {

        List<Order> validOrders = getValidOrders(orders);
        if (validOrders.isEmpty()) {
            return Collections.emptyMap();
        }

        return validOrders.stream()
                .filter(Order::paid)
                .filter(o -> o.amount() >= 500.0)
                .filter(o -> o.category() != null && o.status() != null)
                .collect(Collectors.groupingBy(
                        o -> o.category().toUpperCase(Locale.ROOT),
                        Collectors.groupingBy(
                                o -> o.status().toUpperCase(Locale.ROOT),
                                Collectors.counting()
                        )
                ));


    }

    public static OrderAnalyticsReport generateReport(List<Order> orders) {

        List<Order> validOrders = getValidOrders(orders);

        long validCount = validOrders.size();
        OrderSummary summary = summarizeSuccessfulPaidOrders(orders);
        List<String> tags = getUniqueTags(orders);
        Map<String, Map<String, Long>> categoryStatusMap = countOrdersByCategoryAndStatus(orders);

        return new OrderAnalyticsReport(
                validCount,
                summary,
                tags,
                categoryStatusMap
        );
    }

}
