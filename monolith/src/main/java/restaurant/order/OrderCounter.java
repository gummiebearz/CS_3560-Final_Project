package restaurant.order;

import restaurant.payment.PaymentStrategy;

/** Observer subject + Strategy context: takes payment, then notifies observers. */
public class OrderCounter {

    public void addObserver(OrderObserver observer) {
    }

    public void removeObserver(OrderObserver observer) {
    }

    public String placeOrder(Order order, PaymentStrategy payment) {
        return "";
    }
}
