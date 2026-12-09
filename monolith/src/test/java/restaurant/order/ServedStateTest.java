package restaurant.order;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServedStateTest {
    private final ServedState state = new ServedState();
    private final Order order = new Order(List.of(new Entree("Burger", 9.99)));

    @Test
    void getNameReturnsServed() {
        assertEquals("Served", state.getName());
    }

    @Test
    void startPreparingThrows() {
        assertThrows(IllegalStateException.class, () -> state.startPreparing(order));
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
