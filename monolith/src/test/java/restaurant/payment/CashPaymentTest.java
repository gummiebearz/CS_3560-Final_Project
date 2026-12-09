package restaurant.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CashPaymentTest {

    @Test
    void payReturnsReceiptWithChange() {
        assertEquals("Paid $12.98 in cash. Change: $7.02", new CashPayment(20.00).pay(12.98));
    }

    @Test
    void payWithExactAmountGivesNoChange() {
        assertEquals("Paid $12.98 in cash. Change: $0.00", new CashPayment(12.98).pay(12.98));
    }

    @Test
    void payThrowsWhenNotEnoughCash() {
        assertThrows(IllegalArgumentException.class, () -> new CashPayment(10.00).pay(12.98));
    }
}
