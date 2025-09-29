package payments;

// Client (uses PaymentProcessor without caring about Stripe details)
public class ECommercePlatform {
    private final PaymentProcessor paymentProcessor;

    public ECommercePlatform(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void checkout(double totalAmount) {
        System.out.println("Processing order...");
        paymentProcessor.processPayment(totalAmount);
        System.out.println("Order completed successfully!");
    }
}
