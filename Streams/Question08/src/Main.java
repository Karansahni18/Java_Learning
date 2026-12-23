import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Customer> customers = List.of(
                new Customer("Karan", List.of("laptop", "mouse", "keyboard")),
                new Customer("Rahul", List.of("mouse", "monitor")),       // Overlaps "mouse"
                new Customer("Ayush", List.of()),                         // Empty product list
                new Customer("Jalaj", List.of("laptop", "headphones", "keyboard")) // Overlaps "laptop", "keyboard"
        );

        customers.stream()
                .flatMap(c -> c.getProducts().stream())
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
class Customer {
    private final String name;
    private final List<String> products;

    public Customer(String name, List<String> products) {
        this.name = name;
        this.products = products;
    }

    public String getName() {
        return name;
    }

    public List<String> getProducts() {
        return products;
    }
}