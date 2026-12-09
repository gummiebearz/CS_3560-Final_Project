package restaurant.kitchen;

import restaurant.order.Order;
import restaurant.order.OrderObserver;

import java.util.List;

/** Concrete observer: receives placed orders. */
public class Kitchen implements OrderObserver {

    @Override
    public void onOrderPlaced(Order order) {
    }

    public List<Order> getOrders() {
        return List.of();
    }
}
