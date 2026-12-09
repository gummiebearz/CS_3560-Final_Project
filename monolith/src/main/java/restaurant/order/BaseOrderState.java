package restaurant.order;

/** Default for every action: not allowed. Each state overrides only its valid move. */
abstract class BaseOrderState implements OrderState {

    @Override
    public void startPreparing(Order order) {
        throw notAllowed("start preparing");
    }

    @Override
    public void markReady(Order order) {
        throw notAllowed("mark ready");
    }

    @Override
    public void serve(Order order) {
        throw notAllowed("serve");
    }

    private IllegalStateException notAllowed(String action) {
        return new IllegalStateException("Cannot " + action + " an order that is " + getName());
    }
}
