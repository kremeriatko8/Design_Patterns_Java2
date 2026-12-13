package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Collects mail requests and sends them through registered templates. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> queue = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = Objects.requireNonNull(templates, "templates");
        this.sender = Objects.requireNonNull(sender, "sender");
    }

    public synchronized void addMailInfo(MailInfo info) {
        queue.add(Objects.requireNonNull(info, "info"));
    }

    public synchronized int size() { return queue.size(); }

    /** Sends queued letters once and removes each successfully sent letter. */
    public synchronized int sendAll() {
        int sent = 0;
        while (!queue.isEmpty()) {
            Mail mail = templates.create(queue.get(0));
            sender.send(mail);
            queue.remove(0);
            sent++;
        }
        return sent;
    }
}
