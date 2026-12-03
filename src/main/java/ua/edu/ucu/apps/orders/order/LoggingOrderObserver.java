package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;

/** An extra observer: prints a log line on every status change. Added without changing Order. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[order-log] Order #%d -> %s%n", order.getId(), status);
    }
}
