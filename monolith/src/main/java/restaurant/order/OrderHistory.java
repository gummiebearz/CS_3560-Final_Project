package restaurant.order;

/** Memento caretaker: keeps snapshots for undo (last in, first out). */
public class OrderHistory {

    public void push(OrderMemento memento) {
    }

    public OrderMemento pop() {
        return null;
    }

    public boolean isEmpty() {
        return false;
    }
}
