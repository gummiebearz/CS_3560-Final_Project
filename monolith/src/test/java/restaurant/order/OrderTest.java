package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Drink;
import restaurant.menu.Entree;
import restaurant.menu.MenuItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private final MenuItem burger = new Entree("Burger", 9.99);
    private final MenuItem soda = new Drink("Soda", 1.99);

    @Test
    void getItemsReturnsItemsInOrder() {
        Order order = new Order(List.of(burger, soda));

        assertEquals(List.of(burger, soda), order.getItems());
    }

    @Test
    void getTotalSumsItemPrices() {
        Order order = new Order(List.of(burger, soda));

        assertEquals(11.98, order.getTotal(), 0.001);
    }
}
