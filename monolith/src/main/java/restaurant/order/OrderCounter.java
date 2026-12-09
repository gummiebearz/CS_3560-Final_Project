package restaurant.order;

import restaurant.payment.PaymentStrategy;

import java.util.ArrayList;
import java.util.List;

/** Observer subject + Strategy context: takes payment, then notifies observers. */
public class OrderCounter {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public String placeOrder(Order order, PaymentStrategy payment) {
        String receipt = payment.pay(order.getTotal());
        for (OrderObserver observer : observers) {
            observer.onOrderPlaced(order);
        }
        return receipt;
    }
}
