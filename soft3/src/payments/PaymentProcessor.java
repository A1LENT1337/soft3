package payments;

// Target interface (what the client expects)
public interface PaymentProcessor {
    void processPayment(double amount);
}
