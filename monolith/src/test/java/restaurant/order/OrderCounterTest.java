package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;
import restaurant.payment.CardPayment;
import restaurant.payment.CashPayment;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderCounterTest {
    private final Order order = new OrderBuilder().addItem(new Entree("Burger", 9.99)).build();

    @Test
    void placeOrderReturnsPaymentReceipt() {
        assertEquals("Paid $9.99 by card", new OrderCounter().placeOrder(order, new CardPayment()));
    }

    @Test
    void placeOrderNotifiesEveryObserver() {
        OrderCounter counter = new OrderCounter();
        List<Order> first = new ArrayList<>();
        List<Order> second = new ArrayList<>();
        counter.addObserver(first::add);
        counter.addObserver(second::add);

        counter.placeOrder(order, new CardPayment());

        assertEquals(List.of(order), first);
        assertEquals(List.of(order), second);
    }

    @Test
    void removedObserverIsNotNotified() {
        OrderCounter counter = new OrderCounter();
        List<Order> removed = new ArrayList<>();
        List<Order> kept = new ArrayList<>();
        OrderObserver removedObserver = removed::add;
        counter.addObserver(removedObserver);
        counter.addObserver(kept::add);

        counter.removeObserver(removedObserver);
        counter.placeOrder(order, new CardPayment());

        assertEquals(List.of(), removed);
        assertEquals(List.of(order), kept);
    }

    @Test
    void failedPaymentDoesNotNotifyObservers() {
        OrderCounter counter = new OrderCounter();
        List<Order> received = new ArrayList<>();
        counter.addObserver(received::add);

        assertThrows(IllegalArgumentException.class,
                () -> counter.placeOrder(order, new CashPayment(5.00)));
        assertEquals(List.of(), received);
    }
}
