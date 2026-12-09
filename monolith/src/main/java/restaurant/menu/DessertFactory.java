package restaurant.menu;

import java.util.List;

public class DessertFactory extends MenuItemFactory {
    @Override
    public String getCategory() {
        return "";
    }

    @Override
    public List<String> getItemNames() {
        return null;
    }

    @Override
    public MenuItem createItem(String name) {
        return null;
    }
}
