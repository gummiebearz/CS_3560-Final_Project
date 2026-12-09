package restaurant.order;

import restaurant.menu.MenuItem;

import java.util.List;

/** Memento: a snapshot of the order's items. Only OrderBuilder can read it. */
public class OrderMemento {

    OrderMemento(List<MenuItem> items) {
    }

    List<MenuItem> getItems() {
        return List.of();
    }
}
