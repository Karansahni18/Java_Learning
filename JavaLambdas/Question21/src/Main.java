import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        Predicate<Order> minimumAmount = m -> m.getAmount() >= 1000;
        Predicate<Order> customerNameValid = c -> c.getCustomer() != null
                && !c.getCustomer().isBlank();

        Predicate<Order> validOrder = minimumAmount.and(customerNameValid);

        Function<Order, Double> discount = a -> a.getAmount() * 0.90;
        Function<Double, Double> tax = a -> a + (a * 0.18);
        Function<Double, String> formatter = a -> String.format("Final Amount: $%.2f",a);

        Function<Order, String> orderPipeline = discount.andThen(tax).andThen(formatter);

        Consumer<String> printResult = System.out::println;
        Consumer<String> logResult = result -> System.out.println("[LOG] " + result);

        Consumer<String> finalAction = printResult.andThen(logResult);

        Order order1 = new Order("Karan", 2000);
        Order order2 = new Order("Rahul", 500);
        Order order3 = new Order("   ", 2000);
        Order order4 = new Order(null, 2000);

        processOrder(
                order1,
                validOrder,
                orderPipeline,
                finalAction
        );

        processOrder(
                order2,
                validOrder,
                orderPipeline,
                finalAction
        );

        processOrder(
                order3,
                validOrder,
                orderPipeline,
                finalAction
        );

        processOrder(
                order4,
                validOrder,
                orderPipeline,
                finalAction
        );

        Function<Double,String> taxThenFormat = formatter.compose(tax);
        Function<Order,String> equivalentPipeline = discount.andThen(taxThenFormat);
        System.out.println(
                equivalentPipeline.apply(order1)
        );
    }

    public static void processOrder(
            Order order,
            Predicate<Order> validator,
            Function<Order, String> pipeline,
            Consumer<String> action) {
        if (!validator.test(order)) {
            System.out.println("Order is not valid");
            return;
        }

        String result = pipeline.apply(order);
        action.accept(result);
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