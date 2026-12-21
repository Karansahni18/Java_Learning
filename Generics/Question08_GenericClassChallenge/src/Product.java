public class Product implements Entity {

    private String id;
    private String name;
    private double price;

    @Override
    public String getId() {
        return this.id;
    }

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
