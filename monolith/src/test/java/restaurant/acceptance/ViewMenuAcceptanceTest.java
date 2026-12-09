package restaurant.acceptance;

import org.junit.jupiter.api.Test;
import restaurant.menu.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** UC1 — View menu */
class ViewMenuAcceptanceTest {

    @Test
    void customerSeesTwoItemsPerCategoryWithPrices() {
        // Given a menu with entrees, drinks, and desserts
        Menu menu = new Menu(List.of(new EntreeFactory(), new DrinkFactory(), new DessertFactory()));

        // When the customer views the menu
        List<MenuItem> items = menu.getItems();

        // Then they see 6 items: 2 per category, each with a price
        assertEquals(6, items.size());
        assertEquals(2, items.stream().filter(i -> i instanceof Entree).count());
        assertEquals(2, items.stream().filter(i -> i instanceof Drink).count());
        assertEquals(2, items.stream().filter(i -> i instanceof Dessert).count());
        assertTrue(items.stream().allMatch(i -> i.getPrice() > 0));
    }
}
