package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.kitchen.Kitchen;
import restaurant.menu.DrinkFactory;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;
import restaurant.order.OrderCounter;
import restaurant.payment.CashPayment;

import static org.junit.jupiter.api.Assertions.*;

/** UC5 — View order status (Customer) */
class ViewOrderStatusAcceptanceTest {

    @Test
    void customerSeesStatusChangeAsKitchenWorks() {
        // Given the customer has paid for and placed an order
        Kitchen kitchen = new Kitchen();
        OrderCounter counter = new OrderCounter();
        counter.addObserver(kitchen);
        Order order = new OrderBuilder().addItem(new DrinkFactory().createItem("Coffee")).build();
        counter.placeOrder(order, new CashPayment(5.00));

        // Then they see it as Placed
        assertEquals("Placed", order.getStatus());

        // When the kitchen starts preparing it, then they see Preparing
        kitchen.getOrders().get(0).startPreparing();
        assertEquals("Preparing", order.getStatus());
    }
}
