import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * A mutable OrderItem class representing a line item in an order.
 */
class OrderItem {
    private String productName;
    private int quantity;

    public OrderItem(String productName, int quantity) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.productName = productName;
        this.quantity = quantity;
    }

    /**
     * Copy constructor used for deep copying.
     */
    public OrderItem(OrderItem other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy a null OrderItem.");
        }
        this.productName = other.productName;
        this.quantity = other.quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank.");
        }
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }
}

/**
 * An immutable OrderSnapshot class protecting a multi-level object graph.
 */
final class OrderSnapshot {

    private final String orderId;
    private final List<OrderItem> items;
    private final Date createdAt;

    public OrderSnapshot(String orderId, List<OrderItem> items, Date createdAt) {
        // 1. Validation checks
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be null or blank.");
        }
        if (items == null) {
            throw new IllegalArgumentException("Items list cannot be null.");
        }
        if (createdAt == null) {
            throw new IllegalArgumentException("Created date cannot be null.");
        }

        this.orderId = orderId;
        this.createdAt = new Date(createdAt.getTime()); // Defensive copy for Date

        // 2. Deep copy the items list and every mutable OrderItem element
        this.items = new ArrayList<>();
        for (OrderItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Item list cannot contain null elements.");
            }
            this.items.add(new OrderItem(item)); // Deep copy via copy constructor
        }
    }

    public String getOrderId() {
        return orderId;
    }

    public Date getCreatedAt() {
        return new Date(createdAt.getTime()); // Defensive copy on return
    }

    public List<OrderItem> getItems() {
        // Return an unmodifiable list of deep-copied OrderItems 
        // to prevent both structural list modification and item state mutation.
        List<OrderItem> defensiveCopy = new ArrayList<>();
        for (OrderItem item : this.items) {
            defensiveCopy.add(new OrderItem(item));
        }
        return Collections.unmodifiableList(defensiveCopy);
    }

    /**
     * Functional update: Returns a new OrderSnapshot with the matching item's quantity changed.
     */
    public OrderSnapshot withItemQuantity(String productName, int newQuantity) {
        List<OrderItem> updatedItems = new ArrayList<>();
        for (OrderItem item : this.items) {
            OrderItem clonedItem = new OrderItem(item);
            if (clonedItem.getProductName().equals(productName)) {
                clonedItem.setQuantity(newQuantity);
            }
            updatedItems.add(clonedItem);
        }
        return new OrderSnapshot(this.orderId, updatedItems, this.createdAt);
    }

    public static void main(String[] args) {
        // --- Setup Initial Mutable Objects ---
        List<OrderItem> initialItems = new ArrayList<>();
        OrderItem laptop = new OrderItem("Laptop", 1);
        OrderItem mouse = new OrderItem("Mouse", 2);
        initialItems.add(laptop);
        initialItems.add(mouse);

        Date initialDate = new Date();

        OrderSnapshot snapshot = new OrderSnapshot("ORD-555", initialItems, initialDate);

        System.out.println("=== Initial Snapshot ===");
        printSnapshot(snapshot);

        // --- Test 1: External Mutation Defense (Original List, Date, & Items) ---
        initialItems.add(new OrderItem("Keyboard", 1)); // Modify original list structure
        initialDate.setTime(0);                       // Modify original Date
        laptop.setQuantity(99);                       // Modify original OrderItem directly

        System.out.println("\n=== After Modifying Original Inputs & Nested Objects ===");
        printSnapshot(snapshot); // Snapshot state must remain entirely unchanged

        // --- Test 2: Getter Mutation Defense (Structural & Element Modification) ---
        List<OrderItem> retrievedItems = snapshot.getItems();

        // Attempt structural modification (should throw exception)
        try {
            retrievedItems.add(new OrderItem("Monitor", 1));
        } catch (UnsupportedOperationException e) {
            System.out.println("\n[Caught Expected Error] Cannot structurally modify items list via getter.");
        }

        // Attempt element state modification
        retrievedItems.get(0).setQuantity(500);

        System.out.println("\n=== After Attempting to Mutate Retrieved OrderItem ===");
        printSnapshot(snapshot); // Internal laptop quantity must still be safely 1

        // --- Test 3: Functional Update ---
        OrderSnapshot updatedSnapshot = snapshot.withItemQuantity("Mouse", 5);

        System.out.println("\n=== Original Snapshot (Still Unchanged) ===");
        printSnapshot(snapshot);

        System.out.println("\n=== New Updated Snapshot ===");
        printSnapshot(updatedSnapshot);
    }

    private static void printSnapshot(OrderSnapshot s) {
        System.out.println("Order ID: " + s.getOrderId());
        System.out.println("Created At: " + s.getCreatedAt());
        System.out.print("Items: ");
        for (OrderItem item : s.getItems()) {
            System.out.print("[" + item.getProductName() + " x " + item.getQuantity() + "] ");
        }
        System.out.println();
    }
}