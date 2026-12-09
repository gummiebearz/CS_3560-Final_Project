package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.kitchen.Kitchen;
import restaurant.menu.EntreeFactory;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;
import restaurant.order.OrderCounter;
import restaurant.payment.CardPayment;

import static org.junit.jupiter.api.Assertions.*;

/** UC4 — Update order status (Kitchen) */
class UpdateOrderStatusAcceptanceTest {

    private Order placeBurgerOrder(Kitchen kitchen) {
        OrderCounter counter = new OrderCounter();
        counter.addObserver(kitchen);
        Order order = new OrderBuilder().addItem(new EntreeFactory().createItem("Burger")).build();
        counter.placeOrder(order, new CardPayment());
        return kitchen.getOrders().get(0);
    }

    @Test
    void kitchenMovesOrderFromPlacedToServed() {
        // Given the kitchen has received a placed order
        Kitchen kitchen = new Kitchen();
        Order order = placeBurgerOrder(kitchen);

        // When the kitchen prepares it, marks it ready, and serves it
        order.startPreparing();
        order.markReady();
        order.serve();

        // Then the order is served
        assertEquals("Served", order.getStatus());
    }

    @Test
    void kitchenCannotMoveServedOrderBackToPreparing() {
        // Given a served order
        Kitchen kitchen = new Kitchen();
        Order order = placeBurgerOrder(kitchen);
        order.startPreparing();
        order.markReady();
        order.serve();

        // When the kitchen tries to prepare it again, then it is rejected
        assertThrows(IllegalStateException.class, order::startPreparing);
        assertEquals("Served", order.getStatus());
    }
}
