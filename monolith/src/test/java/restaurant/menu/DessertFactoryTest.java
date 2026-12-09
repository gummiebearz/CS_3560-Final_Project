package restaurant.menu;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DessertFactoryTest {
    private final MenuItemFactory factory = new DessertFactory();

    @Test
    void getCategoryReturnsDessert() {
        assertEquals("Dessert", factory.getCategory());
    }

    @Test
    void getItemNamesReturnsCakeAndIceCream() {
        assertEquals(List.of("Cake", "Ice Cream"), factory.getItemNames());
    }

    @Test
    void createItemReturnsDessertWithNameAndPrice() {
        MenuItem cake = factory.createItem("Cake");

        assertInstanceOf(Dessert.class, cake);
        assertEquals("Cake", cake.getName());
        assertEquals(4.99, cake.getPrice(), 0.001);
    }

    @Test
    void createItemThrowsForUnknownName() {
        assertThrows(IllegalArgumentException.class, () -> factory.createItem("Pie"));
    }
}
