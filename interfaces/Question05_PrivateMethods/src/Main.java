import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        OrderProcessor online = new OrderProcessor.OnlineOrderProcessor();
        OrderProcessor store = new OrderProcessor.StoreOrderProcessor();

        List<OrderProcessor> orders = new ArrayList<OrderProcessor>();
        orders.add(online);
        orders.add(store);

        for (OrderProcessor order : orders) {
            order.processOrder();
            order.processRefund();
        }
    }
}
