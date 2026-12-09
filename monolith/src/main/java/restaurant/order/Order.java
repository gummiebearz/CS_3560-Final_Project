package restaurant.order;

import restaurant.menu.MenuItem;

import java.util.List;

/** Product built by OrderBuilder, and State context (its status). */
public class Order {
    private final List<MenuItem> items;
    private OrderState state = new PlacedState();

    Order(List<MenuItem> items) {
        this.items = List.copyOf(items);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0.0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public String getStatus() {
        return state.getName();
    }

    public void startPreparing() {
        state.startPreparing(this);
    }

    public void markReady() {
        state.markReady(this);
    }

    public void serve() {
        state.serve(this);
    }

    void setState(OrderState state) {
        this.state = state;
    }
}
