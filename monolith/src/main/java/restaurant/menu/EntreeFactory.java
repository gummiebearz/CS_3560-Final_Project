package restaurant.menu;

import java.util.List;

public class EntreeFactory extends MenuItemFactory {

    @Override
    public String getCategory() {
        return "Entree";
    }

    @Override
    public List<String> getItemNames() {
        return List.of("Burger", "Pasta");
    }

    @Override
    public MenuItem createItem(String name) {
        return switch (name) {
            case "Burger" -> new Entree("Burger", 9.99);
            case "Pasta" -> new Entree("Pasta", 12.50);
            default -> throw unknownItem(name);
        };
    }
}
