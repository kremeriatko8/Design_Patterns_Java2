package ua.edu.ucu.apps.orders.mail;

/** Writes a gift letter appropriate for the client's age. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        return new Mail(client.getEmail(), "A gift for you",
                MailTemplate.greeting(client) + "\nWe have a gift for you: " + gift + "!");
    }
}
