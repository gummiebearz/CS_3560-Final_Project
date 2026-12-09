package restaurant.kitchen;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KitchenTest {

    @Test
    void onOrderPlacedAddsOrderToKitchen() {
        Kitchen kitchen = new Kitchen();
        Order order = new OrderBuilder().addItem(new Entree("Burger", 9.99)).build();
        assertEquals(List.of(), kitchen.getOrders());

        kitchen.onOrderPlaced(order);

        assertEquals(List.of(order), kitchen.getOrders());
    }
}
