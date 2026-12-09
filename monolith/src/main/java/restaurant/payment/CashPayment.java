package restaurant.payment;

public class CashPayment implements PaymentStrategy {

    public CashPayment(double amountTendered) {
    }

    @Override
    public String pay(double amount) {
        return "";
    }
}
