package payments;

// Demo
public class AdapterDemo {
    public static void main(String[] args) {
        // Create Stripe (Adaptee)
        StripeGateway stripe = new StripeGateway();

        // Wrap Stripe into Adapter
        PaymentProcessor stripeAdapter = new StripeAdapter(stripe);

        // Client uses Adapter seamlessly
        ECommercePlatform store = new ECommercePlatform(stripeAdapter);

        store.checkout(99.99);
    }
}
