package restaurant.menu;

import java.util.LinkedHashMap;
import java.util.Map;

public class EntreeFactory extends MenuItemFactory {
    private final Map<String, Double> prices = new LinkedHashMap<>();

    public EntreeFactory() {
        prices.put("Burger", 9.99);
        prices.put("Pasta", 12.50);
    }

    @Override
    public String getCategory() {
        return "Entree";
    }

    @Override
    protected Map<String, Double> getPrices() {
        return prices;
    }

    @Override
    protected MenuItem newItem(String name, double price) {
        return new Entree(name, price);
    }
}
