package restaurant.addon;

import org.junit.jupiter.api.Test;
import restaurant.menu.Drink;
import restaurant.menu.Entree;
import restaurant.menu.MenuItem;

import static org.junit.jupiter.api.Assertions.*;

class LargeSizeTest {
    private final MenuItem soda = new Drink("Soda", 1.99);

    @Test
    void getNameAppendsLargeSize() {
        assertEquals("Soda + Large Size", new LargeSize(soda).getName());
    }

    @Test
    void getPriceAddsOneFifty() {
        assertEquals(3.49, new LargeSize(soda).getPrice(), 0.001);
    }

    @Test
    void addOnsCanBeStacked() {
        MenuItem item = new LargeSize(new ExtraCheese(new Entree("Burger", 9.99)));

        assertEquals("Burger + Extra Cheese + Large Size", item.getName());
        assertEquals(12.49, item.getPrice(), 0.001);
    }
}
