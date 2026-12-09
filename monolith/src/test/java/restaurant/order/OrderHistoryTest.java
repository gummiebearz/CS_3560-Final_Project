package restaurant.order;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderHistoryTest {

    @Test
    void isEmptyIsTrueOnlyBeforeSnapshotsArePushed() {
        OrderHistory history = new OrderHistory();
        assertTrue(history.isEmpty());

        history.push(new OrderMemento(List.of()));

        assertFalse(history.isEmpty());
    }

    @Test
    void popReturnsLastPushedSnapshot() {
        OrderHistory history = new OrderHistory();
        OrderMemento first = new OrderMemento(List.of());
        OrderMemento second = new OrderMemento(List.of());
        history.push(first);
        history.push(second);

        assertSame(second, history.pop());
        assertSame(first, history.pop());
    }

    @Test
    void popThrowsWhenEmpty() {
        assertThrows(IllegalStateException.class, () -> new OrderHistory().pop());
    }
}
