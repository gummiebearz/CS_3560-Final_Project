package restaurant.order;

import restaurant.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;

/** Builder (builds an Order step by step) and Memento originator (saves/restores its items). */
public class OrderBuilder {
    private List<MenuItem> items = new ArrayList<>();

    public OrderBuilder addItem(MenuItem item) {
        items.add(item);
        return this;
    }

    public OrderBuilder removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("No item at position " + index);
        }
        items.remove(index);
        return this;
    }

    public OrderMemento save() {
        return new OrderMemento(items);
    }

    public void restore(OrderMemento memento) {
        items = new ArrayList<>(memento.getItems());
    }

    public Order build() {
        return new Order(items);
    }
}
