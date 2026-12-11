package restaurant.menu;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void getItemsReturnsItemsFromEveryFactory() {
        Menu menu = new Menu(List.of(new EntreeFactory(), new DrinkFactory()));

        List<String> names = menu.getItems().stream().map(MenuItem::getName).toList();

        assertEquals(List.of("Burger", "Pasta", "Soda", "Coffee"), names);
    }

    @Test
    void findItemReturnsItemWithThatName() {
        Menu menu = new Menu(List.of(new EntreeFactory(), new DrinkFactory()));

        MenuItem soda = menu.findItem("Soda");

        assertEquals("Soda", soda.getName());
        assertEquals(1.99, soda.getPrice(), 0.001);
    }

    @Test
    void findItemThrowsForItemNotOnMenu() {
        Menu menu = new Menu(List.of(new EntreeFactory()));

        assertThrows(IllegalArgumentException.class, () -> menu.findItem("Soda"));
    }
}
