package restaurant.addon;

import restaurant.menu.MenuItem;

public class ExtraCheese extends AddOnDecorator {
    private static final double PRICE = 1.00;

    public ExtraCheese(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return item.getName() + " + Extra Cheese";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + PRICE;
    }
}
