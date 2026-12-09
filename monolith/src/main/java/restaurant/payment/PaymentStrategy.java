package restaurant.payment;

/** Strategy: a way to pay for an order. Returns a receipt message. */
public interface PaymentStrategy {
    String pay(double amount);
}
