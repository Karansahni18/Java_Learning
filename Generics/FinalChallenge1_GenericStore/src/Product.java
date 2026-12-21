public abstract class Product implements Comparable<Product>, Entity {

    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | $" + price;
    }

    @Override
    public int compareTo(Product other) {
        if(other == null) {
            return 1;
        }

        return Double.compare(this.price,other.price);
    }
}
