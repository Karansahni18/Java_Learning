public interface OrderProcessor {

    default void processOrder() {
        checkAmount();
        System.out.println("Processing order");
    }

    default void processRefund() {
        checkAmount();
        System.out.println("Processing refund");
    }

    private void checkAmount() {
        System.out.println("Checking amount");
    }

    class OnlineOrderProcessor implements OrderProcessor {

    }

    class StoreOrderProcessor implements OrderProcessor {

    }
}
