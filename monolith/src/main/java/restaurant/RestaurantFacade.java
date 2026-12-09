package restaurant;

import restaurant.menu.MenuItem;

import java.util.List;

/** Facade: the single entry point the console uses for every use case. */
public class RestaurantFacade {

    // UC1 — View menu
    public List<MenuItem> getMenu() {
        return List.of();
    }

    // UC2 — Build order
    public void addItem(String itemName, List<String> addOns) {
    }

    public void removeItem(int index) {
    }

    public void undo() {
    }

    public List<MenuItem> getOrderItems() {
        return List.of();
    }

    public double getOrderTotal() {
        return 0.0;
    }

    // UC3 — Pay and place order
    public String payByCash(double amountTendered) {
        return "";
    }

    public String payByCard() {
        return "";
    }

    // UC4 — Update order status (Kitchen); order numbers start at 1
    public int getPlacedOrderCount() {
        return 0;
    }

    public void startPreparing(int orderNumber) {
    }

    public void markReady(int orderNumber) {
    }

    public void serve(int orderNumber) {
    }

    // UC5 — View order status
    public String getOrderStatus(int orderNumber) {
        return "";
    }
}
