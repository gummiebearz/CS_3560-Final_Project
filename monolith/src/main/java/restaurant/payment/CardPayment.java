package restaurant.payment;

public class CardPayment implements PaymentStrategy {

    @Override
    public String pay(double amount) {
        return String.format("Paid $%.2f by card", amount);
    }
}
