package restaurant.addon;

import restaurant.menu.MenuItem;

public class LargeSize extends AddOnDecorator {

    public LargeSize(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return item.getName() + " + Large Size";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + 1.50;
    }
}
