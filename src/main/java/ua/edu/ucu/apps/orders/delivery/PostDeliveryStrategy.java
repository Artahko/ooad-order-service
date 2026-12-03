package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by Ukrposhta: returns a tracking note that starts with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        int count = items == null ? 0 : items.size();
        return String.format("Ukrposhta parcel, tracking UA%09dUA, %d item(s)", NEXT_TRACKING.getAndIncrement(), count);
    }
}
