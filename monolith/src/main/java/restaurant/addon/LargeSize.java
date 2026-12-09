package restaurant.addon;

import restaurant.menu.MenuItem;

public class LargeSize extends AddOnDecorator {

    public LargeSize(MenuItem item) {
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
