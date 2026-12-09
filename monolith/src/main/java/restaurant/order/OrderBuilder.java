package restaurant.order;

import restaurant.menu.MenuItem;

/** Builder (builds an Order step by step) and Memento originator (saves/restores its items). */
public class OrderBuilder {

    public OrderBuilder addItem(MenuItem item) {
        return this;
    }

    public OrderBuilder removeItem(int index) {
        return this;
    }

    public OrderMemento save() {
        return null;
    }

    public void restore(OrderMemento memento) {
    }

    public Order build() {
        return null;
    }
}
