package restaurant.order;

import java.util.ArrayDeque;
import java.util.Deque;

/** Memento caretaker: keeps snapshots for undo (last in, first out). */
public class OrderHistory {
    private final Deque<OrderMemento> snapshots = new ArrayDeque<>();

    public void push(OrderMemento memento) {
        snapshots.push(memento);
    }

    public OrderMemento pop() {
        if (snapshots.isEmpty()) {
            throw new IllegalStateException("Nothing to undo");
        }
        return snapshots.pop();
    }

    public boolean isEmpty() {
        return snapshots.isEmpty();
    }
}
