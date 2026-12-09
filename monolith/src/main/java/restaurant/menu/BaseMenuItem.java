package restaurant.menu;

public abstract class BaseMenuItem implements MenuItem {
    protected BaseMenuItem(String name, double price) {}

    @Override
    public String getName() {
        return "";
    }

    @Override
    public double getPrice() {
        return 0.0;
    }
}
