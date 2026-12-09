package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReadyStateTest {
    private final ReadyState state = new ReadyState();
    private final Order order = new Order(List.of(new Entree("Burger", 9.99)));

    @Test
    void getNameReturnsReady() {
        assertEquals("Ready", state.getName());
    }

    @Test
    void serveMovesReadyOrderToServed() {
        order.setState(state);

        state.serve(order);

        assertEquals("Served", order.getStatus());
    }

    @Test
    void startPreparingThrows() {
        assertThrows(IllegalStateException.class, () -> state.startPreparing(order));
    }

    @Test
    void markReadyThrows() {
        assertThrows(IllegalStateException.class, () -> state.markReady(order));
    }
}
