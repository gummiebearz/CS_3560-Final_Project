package restaurant.addon;

import restaurant.menu.MenuItem;

public class ExtraCheese extends AddOnDecorator {

    public ExtraCheese(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return item.getName() + " + Extra Cheese";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + 1.00;
    }
}
