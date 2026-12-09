package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlacedStateTest {
    private final PlacedState state = new PlacedState();
    private final Order order = new Order(List.of(new Entree("Burger", 9.99)));

    @Test
    void getNameReturnsPlaced() {
        assertEquals("Placed", state.getName());
    }

    @Test
    void startPreparingMovesPlacedOrderToPreparing() {
        order.setState(state);

        state.startPreparing(order);

        assertEquals("Preparing", order.getStatus());
    }

    @Test
    void markReadyThrows() {
        assertThrows(IllegalStateException.class, () -> state.markReady(order));
    }

    @Test
    void serveThrows() {
        assertThrows(IllegalStateException.class, () -> state.serve(order));
    }
}
