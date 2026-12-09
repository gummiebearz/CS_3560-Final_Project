package restaurant.menu;

import java.util.List;

public class DessertFactory extends MenuItemFactory {

    @Override
    public String getCategory() {
        return "Dessert";
    }

    @Override
    public List<String> getItemNames() {
        return List.of("Cake", "Ice Cream");
    }

    @Override
    public MenuItem createItem(String name) {
        return switch (name) {
            case "Cake" -> new Dessert("Cake", 4.99);
            case "Ice Cream" -> new Dessert("Ice Cream", 3.50);
            default -> throw unknownItem(name);
        };
    }
}
