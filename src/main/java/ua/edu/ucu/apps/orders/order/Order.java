package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

/** Context for payment and delivery strategies, and subject for order observers. */
public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong();
    private final long id = NEXT_ID.getAndIncrement();
    private final List<Item> items = new ArrayList<>();
    private final CopyOnWriteArrayList<OrderObserver> observers = new CopyOnWriteArrayList<>();
    private Payment payment;
    private Delivery delivery;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public long getId() { return id; }

    public synchronized void addItem(Item item) {
        items.add(Objects.requireNonNull(item, "item"));
    }

    public synchronized void removeItem(Item item) { items.remove(item); }

    public synchronized List<Item> getItems() { return List.copyOf(items); }

    public synchronized void setPaymentStrategy(Payment payment) { this.payment = payment; }

    public synchronized void setDeliveryStrategy(Delivery delivery) { this.delivery = delivery; }

    public synchronized double calculateTotalPrice() {
        return items.stream().mapToDouble(Item::price).sum();
    }

    public synchronized OrderStatus getStatus() { return status; }

    public synchronized String getTrackingNote() { return trackingNote; }

    public void subscribe(OrderObserver observer) {
        observers.addIfAbsent(Objects.requireNonNull(observer, "observer"));
    }

    public void unsubscribe(OrderObserver observer) { observers.remove(observer); }

    /** Pays, then delivers, notifying observers of each status. */
    public synchronized boolean processOrder() {
        if (payment == null || delivery == null || items.isEmpty()) {
            throw new IllegalStateException("order requires items, payment, and delivery");
        }
        if (!payment.pay(calculateTotalPrice())) {
            changeStatus(OrderStatus.PAYMENT_FAILED);
            return false;
        }
        changeStatus(OrderStatus.PAID);
        trackingNote = delivery.deliver(List.copyOf(items));
        changeStatus(OrderStatus.SHIPPED);
        return true;
    }

    private void changeStatus(OrderStatus newStatus) {
        status = newStatus;
        for (OrderObserver observer : observers) {
            observer.update(this, newStatus);
        }
    }
}
