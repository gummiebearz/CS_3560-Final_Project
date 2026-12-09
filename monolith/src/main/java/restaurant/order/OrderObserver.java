package restaurant.order;

/** Observer: gets notified when an order is placed. */
public interface OrderObserver {
    void onOrderPlaced(Order order);
}
