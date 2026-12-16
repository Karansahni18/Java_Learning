import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>(List.of(
                new Product(104, "Keyboard", 3000, 4.5),
                new Product(101, "Mouse",    1500, null),
                new Product(103, "Monitor", 15000, 4.5),
                new Product(102, "Laptop",  80000, 4.8),
                new Product(105, "Webcam",   3000, null)
        ));

        products.sort(null);

        products.forEach(System.out::println);

        Comparator<Product> comparator1 =
                Comparator.comparing(Product::getRating,
                        Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparingDouble(Product::getPrice)
                .thenComparingInt(Product::getId);



        System.out.println();
        products.sort(comparator1);
        products.forEach(System.out::println);
    }
}
class Product implements Comparable<Product> {

    private final int id;
    private final String name;
    private final double price;
    private final Double rating;

    Product(int id, String name, double price, Double rating) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    @Override
    public int compareTo(Product o) {
        return Integer.compare(this.id, o.id);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return "%-8s %-8.2f (ID : %d) %-6s".formatted(
                name,
                price,
                id,
                rating == null ? "null" : String.format("%.1f", rating)
        );
    }
}