package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by DHL: returns a tracking note that starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        int count = items == null ? 0 : items.size();
        return String.format("DHL express, tracking DHL%08d, %d item(s)", NEXT_TRACKING.getAndIncrement(), count);
    }
}
