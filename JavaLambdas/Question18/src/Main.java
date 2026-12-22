import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class Main {

    public static void main(String[] args) {

        Predicate<Order> validator = o -> o.getAmount() >= 1000;
        Function<Order,Double> discountCalculator = o -> o.getAmount() * 0.90;
        UnaryOperator<Double> taxOperation = a -> a + (a * 0.18);
        Consumer<Double> action = amount ->
                System.out.printf("Final amount : %.2f%n", amount);

        Order validOrder = new Order("Alice", 1200.0);
        Order invalidOrder = new Order("Bob", 800.0);

        System.out.println("Processing Alice's order:");
        processOrder(validOrder, validator, discountCalculator, taxOperation, action);

        System.out.println("Processing Bob's order:");
        processOrder(invalidOrder, validator, discountCalculator, taxOperation, action);
    }

    static void processOrder(
            Order order,
            Predicate<Order> validator,
            Function<Order, Double> discount,
            UnaryOperator<Double> tax,
            Consumer<Double> output) {
        if (validator.test(order)) {
            Double discountedAmount = discount.apply(order);
            Double taxedAmount = tax.apply(discountedAmount);
            output.accept(taxedAmount);
        } else {
            System.out.println("Order rejected: Amount below minimum threshold.");
        }
    }
}

class Order {
    private String customer;
    private double amount;

    public Order(String customer, double amount) {
        this.customer = customer;
        this.amount = amount;
    }

    public String getCustomer() {
        return customer;
    }

    public double getAmount() {
        return amount;
    }
}