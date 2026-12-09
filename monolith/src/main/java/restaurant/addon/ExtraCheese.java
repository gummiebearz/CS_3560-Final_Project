package restaurant.addon;

import restaurant.menu.MenuItem;

public class ExtraCheese extends AddOnDecorator {

    public ExtraCheese(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public double getPrice() {
        return 0.0;
    }
}
