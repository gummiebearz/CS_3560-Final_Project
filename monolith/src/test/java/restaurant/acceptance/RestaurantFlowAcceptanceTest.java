package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.RestaurantFacade;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** All use cases end to end through the single entry point (Facade) */
class RestaurantFlowAcceptanceTest {

    @Test
    void customerOrdersAndKitchenServesThroughFacade() {
        RestaurantFacade restaurant = new RestaurantFacade();

        // UC1: the customer views the menu
        assertEquals(6, restaurant.getMenu().size());

        // UC2: builds an order, removes the Soda by mistake, and undoes it
        restaurant.addItem("Burger", List.of("Extra Cheese"));
        restaurant.addItem("Soda", List.of());
        restaurant.removeItem(1);
        restaurant.undo();
        assertEquals(12.98, restaurant.getOrderTotal(), 0.001);

        // UC3: pays $20 in cash and the order is placed
        assertEquals("Paid $12.98 in cash. Change: $7.02", restaurant.payByCash(20.00));

        // UC5: the customer sees the order as Placed
        assertEquals("Placed", restaurant.getOrderStatus(1));

        // UC4: the kitchen prepares, readies, and serves it
        restaurant.startPreparing(1);
        restaurant.markReady(1);
        restaurant.serve(1);
        assertEquals("Served", restaurant.getOrderStatus(1));

        // And a served order cannot go back to Preparing
        assertThrows(IllegalStateException.class, () -> restaurant.startPreparing(1));
    }

    @Test
    void customerCannotAddCheeseToADrink() {
        RestaurantFacade restaurant = new RestaurantFacade();

        // Given a Soda only offers Large Size
        assertEquals(List.of("Large Size"), restaurant.getAddOnsFor("Soda"));

        // When the customer asks for a Soda with Extra Cheese, then it is rejected
        assertThrows(IllegalArgumentException.class,
                () -> restaurant.addItem("Soda", List.of("Extra Cheese")));

        // And nothing is added to the order
        assertEquals(List.of(), restaurant.getOrderItems());
    }
}
