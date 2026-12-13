package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Ukrposhta delivery strategy. */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "Ukrposhta: " + itemSummary(items);
    }

    private static String itemSummary(List<Item> items) {
        if (items == null) {
            throw new IllegalArgumentException("items are required");
        }
        return items.size() + " item(s)";
    }
}
