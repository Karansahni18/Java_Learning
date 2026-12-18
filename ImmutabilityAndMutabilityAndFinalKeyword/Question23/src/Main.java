import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        Product p = new Product("Laptop", 80000);

        products.add(p);

        Order order = new Order(101, products);

// These must NOT be able to change Order's state:
        products.add(new Product("Mouse", 1000));

        order.getProducts().clear();

        p.setPrice(70000);
    }
}
class Product {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
class Order {

    private final int orderId;
    private final List<Product> products;

    public Order(int orderId, List<Product> products) {
        this.orderId = orderId;

        List<Product> safeProducts = new ArrayList<>();
        if(products != null) {

            for(Product p : products) {
                safeProducts.add(new Product(p.getName(), p.getPrice()));
            }
        }
        this.products = List.copyOf(safeProducts);
    }

    public int getOrderId() {
        return orderId;
    }

    public List<Product> getProducts() {
        List<Product> safeProducts = new ArrayList<>();
        for (Product p : this.products) {
            safeProducts.add(new Product(p.getName(), p.getPrice()));
        }
        return List.copyOf(safeProducts);
    }
}