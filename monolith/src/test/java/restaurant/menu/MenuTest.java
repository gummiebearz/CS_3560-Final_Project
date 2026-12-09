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
}
