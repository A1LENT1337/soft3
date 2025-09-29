package payments;

// Adaptee (third-party library with incompatible interface)
public class StripeGateway {
    public void charge(double amountInDollars) {
        System.out.println("Charging $" + amountInDollars + " using Stripe API.");
    }
}
