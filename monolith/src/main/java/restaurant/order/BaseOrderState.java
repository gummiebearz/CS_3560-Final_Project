package restaurant.order;

/** Default for every action: not allowed. Each state overrides only its valid move. */
abstract class BaseOrderState implements OrderState {

    @Override
    public void startPreparing(Order order) {
    }

    @Override
    public void markReady(Order order) {
    }

    @Override
    public void serve(Order order) {
    }
}
