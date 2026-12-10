package restaurant.menu;

import java.util.List;

public class Drink extends BaseMenuItem {
    public Drink(String name, double price) {
        super(name, price);
    }

    @Override
    public List<String> getAvailableAddOns() {
        return List.of("Large Size");
    }
}
