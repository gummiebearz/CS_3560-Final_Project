package restaurant.menu;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private final List<MenuItemFactory> factories;

    public Menu(List<MenuItemFactory> factories) {
        this.factories = List.copyOf(factories);
    }

    public List<MenuItem> getItems() {
        List<MenuItem> items = new ArrayList<>();
        for (MenuItemFactory factory : factories) {
            for (String name : factory.getItemNames()) {
                items.add(factory.createItem(name));
            }
        }
        return items;
    }

    public MenuItem findItem(String name) {
        for (MenuItemFactory factory : factories) {
            if (factory.getItemNames().contains(name)) {
                return factory.createItem(name);
            }
        }
        throw new IllegalArgumentException("Not on the menu: " + name);
    }
}
