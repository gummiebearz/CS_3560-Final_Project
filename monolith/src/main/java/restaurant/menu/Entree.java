package restaurant.menu;

import java.util.List;

public class Entree extends BaseMenuItem {
    public Entree(String name, double price) {
        super(name, price);
    }

    @Override
    public List<String> getAvailableAddOns() {
        return List.of("Extra Cheese", "Large Size");
    }
}
