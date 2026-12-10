package restaurant.menu;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EntreeFactoryTest {
    private final MenuItemFactory factory = new EntreeFactory();

    @Test
    void getCategoryReturnsEntree() {
        assertEquals("Entree", factory.getCategory());
    }

    @Test
    void getItemNamesReturnsBurgerAndPasta() {
        assertEquals(List.of("Burger", "Pasta"), factory.getItemNames());
    }

    @Test
    void createItemReturnsEntreeWithNameAndPrice() {
        MenuItem burger = factory.createItem("Burger");

        assertInstanceOf(Entree.class, burger);
        assertEquals("Burger", burger.getName());
        assertEquals(9.99, burger.getPrice(), 0.001);
    }

    @Test
    void createItemThrowsForUnknownName() {
        assertThrows(IllegalArgumentException.class, () -> factory.createItem("Pizza"));
    }

    @Test
    void createdEntreeOffersExtraCheeseAndLargeSize() {
        assertEquals(List.of("Extra Cheese", "Large Size"), factory.createItem("Burger").getAvailableAddOns());
    }
}
