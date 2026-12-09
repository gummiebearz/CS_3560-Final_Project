package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PreparingStateTest {
    private final PreparingState state = new PreparingState();
    private final Order order = new Order(List.of(new Entree("Burger", 9.99)));

    @Test
    void getNameReturnsPreparing() {
        assertEquals("Preparing", state.getName());
    }

    @Test
    void markReadyMovesPreparingOrderToReady() {
        order.setState(state);

        state.markReady(order);

        assertEquals("Ready", order.getStatus());
    }

    @Test
    void startPreparingThrows() {
        assertThrows(IllegalStateException.class, () -> state.startPreparing(order));
    }

    @Test
    void serveThrows() {
        assertThrows(IllegalStateException.class, () -> state.serve(order));
    }
}
