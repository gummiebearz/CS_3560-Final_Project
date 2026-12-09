package restaurant.order;

class PlacedState extends BaseOrderState {

    @Override
    public String getName() {
        return "Placed";
    }

    @Override
    public void startPreparing(Order order) {
        order.setState(new PreparingState());
    }
}
