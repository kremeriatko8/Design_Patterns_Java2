package ua.edu.ucu.apps.orders.mail;

import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;

/** E-mails the customer about every order status change. */
public class EmailOrderNotifier implements OrderObserver {
    private final Client client;
    private final MailSender sender;

    public EmailOrderNotifier(Client client, MailSender sender) {
        this.client = java.util.Objects.requireNonNull(client, "client");
        this.sender = java.util.Objects.requireNonNull(sender, "sender");
    }

    @Override
    public void update(Order order, OrderStatus status) {
        sender.send(new Mail(client.getEmail(), "Order #" + order.getId() + ": " + status,
                "Your order status is " + status + "."));
    }
}
