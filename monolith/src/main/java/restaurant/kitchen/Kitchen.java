package restaurant.kitchen;

import restaurant.order.Order;
import restaurant.order.OrderObserver;

import java.util.ArrayList;
import java.util.List;

/** Concrete observer: receives placed orders. */
public class Kitchen implements OrderObserver {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void onOrderPlaced(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }
}
