import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        Map<ProductKey, Integer> inventory = new HashMap<>();

        ProductKey k1 = new ProductKey(101, "Delhi");
        ProductKey k2 = new ProductKey(101, "Delhi");
        ProductKey k3 = new ProductKey(101, "Jaipur");

        System.out.println(k1.equals(k2));
        System.out.println(k1.equals(k3));

        inventory.put(k1, 50);
        inventory.put(k2, 100);
        inventory.put(k3, 50);

        System.out.println(inventory.size());
        System.out.println(inventory.get(k1));
    }
}

class ProductKey {
    private final int productId;
    private final String warehouse;

    ProductKey(int productId, String warehouse) {
        this.productId = productId;
        this.warehouse = warehouse;
    }

    public int getProductId() {
        return productId;
    }

    public String getWarehouse() {
        return warehouse;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        ProductKey that = (ProductKey) o;
        return getProductId() == that.getProductId() && Objects.equals(getWarehouse(), that.getWarehouse());
    }

    @Override
    public int hashCode() {
        int result = getProductId();
        result = 31 * result + Objects.hashCode(getWarehouse());
        return result;
    }

    @Override
    public String toString() {
        return "(" + productId + ", \"" + warehouse + "\")";
    }
}