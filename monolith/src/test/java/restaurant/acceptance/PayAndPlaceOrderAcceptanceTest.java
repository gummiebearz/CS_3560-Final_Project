package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.addon.ExtraCheese;
import restaurant.kitchen.Kitchen;
import restaurant.menu.DrinkFactory;
import restaurant.menu.EntreeFactory;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;
import restaurant.order.OrderCounter;
import restaurant.payment.CardPayment;
import restaurant.payment.CashPayment;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** UC3 — Pay and place order */
class PayAndPlaceOrderAcceptanceTest {

    private Order burgerWithCheeseAndSoda() {
        return new OrderBuilder()
                .addItem(new ExtraCheese(new EntreeFactory().createItem("Burger")))
                .addItem(new DrinkFactory().createItem("Soda"))
                .build();
    }

    @Test
    void customerPaysCashAndKitchenIsNotified() {
        // Given an order of $12.98 and a kitchen listening to the counter
        Order order = burgerWithCheeseAndSoda();
        Kitchen kitchen = new Kitchen();
        OrderCounter counter = new OrderCounter();
        counter.addObserver(kitchen);

        // When the customer pays $20 in cash
        String receipt = counter.placeOrder(order, new CashPayment(20.00));

        // Then they get their change and the kitchen receives the order
        assertEquals("Paid $12.98 in cash. Change: $7.02", receipt);
        assertEquals(List.of(order), kitchen.getOrders());
    }

    @Test
    void customerPaysByCardAndKitchenIsNotified() {
        // Given an order of $12.98 and a kitchen listening to the counter
        Order order = burgerWithCheeseAndSoda();
        Kitchen kitchen = new Kitchen();
        OrderCounter counter = new OrderCounter();
        counter.addObserver(kitchen);

        // When the customer pays by card
        String receipt = counter.placeOrder(order, new CardPayment());

        // Then the card is charged and the kitchen receives the order
        assertEquals("Paid $12.98 by card", receipt);
        assertEquals(List.of(order), kitchen.getOrders());
    }
}
