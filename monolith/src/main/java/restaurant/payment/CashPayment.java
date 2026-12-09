package restaurant.payment;

public class CashPayment implements PaymentStrategy {
    private final double amountTendered;

    public CashPayment(double amountTendered) {
        this.amountTendered = amountTendered;
    }

    @Override
    public String pay(double amount) {
        if (amountTendered < amount) {
            throw new IllegalArgumentException(String.format("Not enough cash: need $%.2f", amount));
        }
        return String.format("Paid $%.2f in cash. Change: $%.2f", amount, amountTendered - amount);
    }
}
