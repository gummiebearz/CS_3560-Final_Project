package restaurant.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardPaymentTest {

    @Test
    void payReturnsCardReceipt() {
        assertEquals("Paid $12.98 by card", new CardPayment().pay(12.98));
    }
}
