import java.util.*;
import java.util.stream.Collectors;

record Order(String orderId, String customerName, String category, double amount) {}

record OrderSummary(String commaSeparatedIds, long totalOrders, double totalAmount, double averageAmount) {}

public class Main {

    public static OrderSummary summarizeOrders(List<Order> orders) {
        if (orders == null || orders.isEmpty()) {
            return new OrderSummary("", 0, 0.0, 0.0);
        }

        String ids = orders.stream()
                .map(Order::orderId)
                .collect(Collectors.joining(", "));

        DoubleSummaryStatistics stats = orders.stream()
                .collect(Collectors.summarizingDouble(Order::amount));

        return new OrderSummary(
                ids,
                stats.getCount(),
                stats.getSum(),
                stats.getAverage()
        );
    }
}