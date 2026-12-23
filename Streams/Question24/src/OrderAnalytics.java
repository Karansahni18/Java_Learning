import java.util.*;
import java.util.stream.Collectors;

record Order(String orderId, String category, String status, double amount) {}

public class OrderAnalytics {

    public static Map<String, Map<String, Long>> getOrderAnalytics(List<Order> orders) {
        return orders.stream()
                .filter(o -> o.amount() >= 500.0)
                .collect(
                        Collectors.groupingBy(
                                Order::category,
                                Collectors.groupingBy(
                                        Order::status,
                                        Collectors.counting()
                                )
                        )
                );
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("O1", "Electronics", "SHIPPED", 1200.0),
                new Order("O2", "Electronics", "SHIPPED", 800.0),
                new Order("O3", "Clothing", "PENDING", 450.0), // Ignored (< 500)
                new Order("O1", "Electronics", "SHIPPED", 1200.0) // Duplicate order ID
        );

        Map<String, Map<String, Long>> analytics = getOrderAnalytics(orders);
        System.out.println(analytics);
    }
}