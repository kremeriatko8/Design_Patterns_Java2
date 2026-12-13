package ua.edu.ucu.apps.orders.mail;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/** Selects letter strategies by code. */
public class MailTemplates {
    private final Map<MailCode, MailTemplate> templates = new EnumMap<>(MailCode.class);

    public MailTemplates() {
        register(MailCode.BIRTHDAY, new BirthdayMail());
        register(MailCode.GIFT, new GiftMail());
    }

    public final void register(MailCode code, MailTemplate template) {
        templates.put(Objects.requireNonNull(code, "code"), Objects.requireNonNull(template, "template"));
    }

    public Mail create(MailInfo info) {
        Objects.requireNonNull(info, "info");
        Objects.requireNonNull(info.client(), "client");
        MailTemplate template = templates.get(info.mailCode());
        if (template == null) {
            throw new IllegalArgumentException("no template registered for " + info.mailCode());
        }
        return template.create(info.client());
    }
}
