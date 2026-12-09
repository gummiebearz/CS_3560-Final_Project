package restaurant.order;

/** State: what an order can do depends on its current status. */
interface OrderState {
    String getName();

    void startPreparing(Order order);

    void markReady(Order order);

    void serve(Order order);
}
