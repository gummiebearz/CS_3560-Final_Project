package restaurant.menu;

import java.util.List;

public class Dessert extends BaseMenuItem {
    public Dessert(String name, double price) {
        super(name, price);
    }

    @Override
    public List<String> getAvailableAddOns() {
        return List.of();
    }
}
