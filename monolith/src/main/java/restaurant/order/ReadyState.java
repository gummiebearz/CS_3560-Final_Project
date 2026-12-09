package restaurant.order;

class ReadyState extends BaseOrderState {

    @Override
    public String getName() {
        return "Ready";
    }

    @Override
    public void serve(Order order) {
        order.setState(new ServedState());
    }
}
