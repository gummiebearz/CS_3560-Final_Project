package restaurant.menu;

import java.util.LinkedHashMap;
import java.util.Map;

public class DessertFactory extends MenuItemFactory {
    private final Map<String, Double> prices = new LinkedHashMap<>();

    public DessertFactory() {
        prices.put("Cake", 4.99);
        prices.put("Ice Cream", 3.50);
    }

    @Override
    public String getCategory() {
        return "Dessert";
    }

    @Override
    protected Map<String, Double> getPrices() {
        return prices;
    }

    @Override
    protected MenuItem newItem(String name, double price) {
        return new Dessert(name, price);
    }
}
