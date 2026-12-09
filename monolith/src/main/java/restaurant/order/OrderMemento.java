package restaurant.order;

import restaurant.menu.MenuItem;

import java.util.List;

/** Memento: a snapshot of the order's items. Only OrderBuilder can read it. */
public class OrderMemento {
    private final List<MenuItem> items;

    OrderMemento(List<MenuItem> items) {
        this.items = List.copyOf(items);
    }

    List<MenuItem> getItems() {
        return items;
    }
}
