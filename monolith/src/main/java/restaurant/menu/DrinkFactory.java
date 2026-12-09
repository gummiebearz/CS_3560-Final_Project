package restaurant.menu;

import java.util.List;

public class DrinkFactory extends MenuItemFactory {

    @Override
    public String getCategory() {
        return "Drink";
    }

    @Override
    public List<String> getItemNames() {
        return List.of("Soda", "Coffee");
    }

    @Override
    public MenuItem createItem(String name) {
        return switch (name) {
            case "Soda" -> new Drink("Soda", 1.99);
            case "Coffee" -> new Drink("Coffee", 2.50);
            default -> throw unknownItem(name);
        };
    }
}
