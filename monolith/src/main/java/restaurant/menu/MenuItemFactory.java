package restaurant.menu;

import java.util.List;
import java.util.Map;

/**
 * Factory Method: createItem() is shared; each subclass overrides the
 * factory method newItem() to decide which concrete MenuItem to create.
 */
public abstract class MenuItemFactory {

    public abstract String getCategory();

    /** Item names mapped to prices, in menu order. */
    protected abstract Map<String, Double> getPrices();

    /** The factory method. */
    protected abstract MenuItem newItem(String name, double price);

    public List<String> getItemNames() {
        return List.copyOf(getPrices().keySet());
    }

    public MenuItem createItem(String name) {
        Double price = getPrices().get(name);
        if (price == null) {
            throw new IllegalArgumentException("Unknown " + getCategory() + ": " + name);
        }
        return newItem(name, price);
    }
}
