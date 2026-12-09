package restaurant.order;

class PreparingState extends BaseOrderState {

    @Override
    public String getName() {
        return "Preparing";
    }

    @Override
    public void markReady(Order order) {
        order.setState(new ReadyState());
    }
}
