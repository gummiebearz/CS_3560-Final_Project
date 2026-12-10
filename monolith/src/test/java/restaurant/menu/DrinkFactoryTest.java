package restaurant.menu;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DrinkFactoryTest {
    private final MenuItemFactory factory = new DrinkFactory();

    @Test
    void getCategoryReturnsDrink() {
        assertEquals("Drink", factory.getCategory());
    }

    @Test
    void getItemNamesReturnsSodaAndCoffee() {
        assertEquals(List.of("Soda", "Coffee"), factory.getItemNames());
    }

    @Test
    void createItemReturnsDrinkWithNameAndPrice() {
        MenuItem coffee = factory.createItem("Coffee");

        assertInstanceOf(Drink.class, coffee);
        assertEquals("Coffee", coffee.getName());
        assertEquals(2.50, coffee.getPrice(), 0.001);
    }

    @Test
    void createItemThrowsForUnknownName() {
        assertThrows(IllegalArgumentException.class, () -> factory.createItem("Juice"));
    }

    @Test
    void createdDrinkOffersLargeSize() {
        assertEquals(List.of("Large Size"), factory.createItem("Soda").getAvailableAddOns());
    }
}
