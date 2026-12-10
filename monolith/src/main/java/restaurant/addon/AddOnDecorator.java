package restaurant.addon;

import restaurant.menu.MenuItem;

import java.util.List;

/** Decorator: wraps a MenuItem and adds to its name and price. */
public abstract class AddOnDecorator implements MenuItem {
    protected final MenuItem item;

    protected AddOnDecorator(MenuItem item) {
        this.item = item;
    }

    @Override
    public List<String> getAvailableAddOns() {
        return item.getAvailableAddOns();
    }
}
