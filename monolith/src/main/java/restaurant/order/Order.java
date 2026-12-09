package restaurant.order;

import restaurant.menu.MenuItem;

import java.util.List;

/** Product built by OrderBuilder. */
public class Order {

    Order(List<MenuItem> items) {
    }

    public List<MenuItem> getItems() {
        return List.of();
    }

    public double getTotal() {
        return 0.0;
    }
}
