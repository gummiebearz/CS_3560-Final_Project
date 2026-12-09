package restaurant.menu;

import java.util.List;

/** Factory Method: each subclass decides which concrete MenuItem to create. */
public abstract class MenuItemFactory {

    public abstract String getCategory();

    public abstract List<String> getItemNames();

    public abstract MenuItem createItem(String name);

    protected IllegalArgumentException unknownItem(String name) {
        return new IllegalArgumentException("Unknown " + getCategory() + ": " + name);
    }
}
