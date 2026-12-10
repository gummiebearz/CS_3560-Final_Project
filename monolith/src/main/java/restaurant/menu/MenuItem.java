package restaurant.menu;

import java.util.List;

public interface MenuItem {
    String getName();
    double getPrice();

    List<String> getAvailableAddOns();
}
