package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Drink;
import restaurant.menu.Entree;
import restaurant.menu.MenuItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderBuilderTest {
    private final MenuItem burger = new Entree("Burger", 9.99);
    private final MenuItem soda = new Drink("Soda", 1.99);

    @Test
    void addItemAddsItemsToTheOrder() {
        Order order = new OrderBuilder().addItem(burger).addItem(soda).build();

        assertEquals(List.of(burger, soda), order.getItems());
    }

    @Test
    void removeItemRemovesItemAtIndex() {
        Order order = new OrderBuilder().addItem(burger).addItem(soda).removeItem(0).build();

        assertEquals(List.of(soda), order.getItems());
    }

    @Test
    void removeItemThrowsForInvalidIndex() {
        OrderBuilder builder = new OrderBuilder().addItem(burger);

        assertThrows(IllegalArgumentException.class, () -> builder.removeItem(5));
    }

    @Test
    void buildReturnsOrderWithTotal() {
        Order order = new OrderBuilder().addItem(burger).addItem(soda).build();

        assertEquals(11.98, order.getTotal(), 0.001);
    }

    @Test
    void saveReturnsSnapshotOfCurrentItems() {
        OrderMemento memento = new OrderBuilder().addItem(burger).save();

        assertEquals(List.of(burger), memento.getItems());
    }

    @Test
    void restoreReturnsItemsToSnapshot() {
        OrderBuilder builder = new OrderBuilder().addItem(burger);
        OrderMemento memento = builder.save();
        builder.addItem(soda);

        builder.restore(memento);

        assertEquals(List.of(burger), builder.build().getItems());
    }
}
