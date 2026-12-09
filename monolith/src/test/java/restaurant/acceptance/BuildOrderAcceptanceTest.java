package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.addon.ExtraCheese;
import restaurant.menu.DrinkFactory;
import restaurant.menu.EntreeFactory;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;
import restaurant.order.OrderHistory;

import static org.junit.jupiter.api.Assertions.*;

/** UC2 — Build order (add / customize / remove / undo) */
class BuildOrderAcceptanceTest {

    @Test
    void customerAddsCustomizesRemovesAndUndoes() {
        // Given an empty order
        OrderBuilder builder = new OrderBuilder();
        OrderHistory history = new OrderHistory();

        // When the customer adds a Burger with extra cheese and a Soda
        history.push(builder.save());
        builder.addItem(new ExtraCheese(new EntreeFactory().createItem("Burger")));
        history.push(builder.save());
        builder.addItem(new DrinkFactory().createItem("Soda"));

        // And removes the Soda
        history.push(builder.save());
        builder.removeItem(1);

        // And undoes the last action
        builder.restore(history.pop());

        // Then the order has the customized Burger and the Soda again
        Order order = builder.build();
        assertEquals(2, order.getItems().size());
        assertEquals("Burger + Extra Cheese", order.getItems().get(0).getName());
        assertEquals("Soda", order.getItems().get(1).getName());
        assertEquals(12.98, order.getTotal(), 0.001);
    }
}
