package restaurant.menu;

import java.util.LinkedHashMap;
import java.util.Map;

public class DrinkFactory extends MenuItemFactory {
    private final Map<String, Double> prices = new LinkedHashMap<>();

    public DrinkFactory() {
        prices.put("Soda", 1.99);
        prices.put("Coffee", 2.50);
    }

    @Override
    public String getCategory() {
        return "Drink";
    }

    @Override
    protected Map<String, Double> getPrices() {
        return prices;
    }

    @Override
    protected MenuItem newItem(String name, double price) {
        return new Drink(name, price);
    }
}
