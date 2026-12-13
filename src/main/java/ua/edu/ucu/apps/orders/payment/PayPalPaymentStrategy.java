package ua.edu.ucu.apps.orders.payment;

/** Accepts a plausible e-mail account and records successful charges. */
public class PayPalPaymentStrategy implements Payment {
    private final boolean validAccount;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.validAccount = email != null
                && email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                && email.indexOf('@') == email.lastIndexOf('@');
    }

    @Override
    public boolean pay(double amount) {
        if (!validAccount || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
