public enum OrderStatus {

    PENDING,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    public String getMessage() {

        return switch(this) {
            case PENDING -> "Preparing Order";
            case SHIPPED -> "On the Way";
            case DELIVERED -> "Delivered Successfully";
            case CANCELLED -> "Order Cancelled";
        };
    }

    public void displayStatus() {
        System.out.println(getMessage());
    }
}
