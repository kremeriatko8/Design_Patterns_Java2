package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** DHL delivery strategy. */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        if (items == null) {
            throw new IllegalArgumentException("items are required");
        }
        return "DHL: " + items.size() + " item(s)";
    }
}
