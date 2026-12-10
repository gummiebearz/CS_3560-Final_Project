package restaurant.addon;

import org.junit.jupiter.api.Test;
import restaurant.menu.Entree;
import restaurant.menu.MenuItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExtraCheeseTest {
    private final MenuItem burger = new Entree("Burger", 9.99);

    @Test
    void getNameAppendsExtraCheese() {
        assertEquals("Burger + Extra Cheese", new ExtraCheese(burger).getName());
    }

    @Test
    void getPriceAddsOneDollar() {
        assertEquals(10.99, new ExtraCheese(burger).getPrice(), 0.001);
    }

    @Test
    void getAvailableAddOnsComesFromWrappedItem() {
        assertEquals(List.of("Extra Cheese", "Large Size"), new ExtraCheese(burger).getAvailableAddOns());
    }
}
