package restaurant;

import restaurant.addon.ExtraCheese;
import restaurant.addon.LargeSize;
import restaurant.kitchen.Kitchen;
import restaurant.menu.DessertFactory;
import restaurant.menu.DrinkFactory;
import restaurant.menu.EntreeFactory;
import restaurant.menu.Menu;
import restaurant.menu.MenuItem;
import restaurant.order.Order;
import restaurant.order.OrderBuilder;
import restaurant.order.OrderCounter;
import restaurant.order.OrderHistory;
import restaurant.order.OrderMemento;
import restaurant.payment.CardPayment;
import restaurant.payment.CashPayment;
import restaurant.payment.PaymentStrategy;

import java.util.List;

/** Facade: the single entry point the console uses for every use case. */
public class RestaurantFacade {
    private final Menu menu = new Menu(List.of(new EntreeFactory(), new DrinkFactory(), new DessertFactory()));
    private final OrderCounter counter = new OrderCounter();
    private final Kitchen kitchen = new Kitchen();
    private OrderBuilder builder = new OrderBuilder();
    private OrderHistory history = new OrderHistory();

    public RestaurantFacade() {
        counter.addObserver(kitchen);
    }

    // UC1 — View menu
    public List<MenuItem> getMenu() {
        return menu.getItems();
    }

    // UC2 — Build order
    public void addItem(String itemName, List<String> addOns) {
        MenuItem item = createOrderItem(itemName, addOns);
        recordChange(() -> builder.addItem(item));
    }

    public List<String> getAddOnsFor(String itemName) {
        return findMenuItem(itemName).getAvailableAddOns();
    }

    public void removeItem(int index) {
        recordChange(() -> builder.removeItem(index));
    }

    public void undo() {
        builder.restore(history.pop());
    }

    public List<MenuItem> getOrderItems() {
        return builder.build().getItems();
    }

    public double getOrderTotal() {
        return builder.build().getTotal();
    }

    // UC3 — Pay and place order
    public String payByCash(double amountTendered) {
        return placeOrder(new CashPayment(amountTendered));
    }

    public String payByCard() {
        return placeOrder(new CardPayment());
    }

    // UC4 — Update order status (Kitchen); order numbers start at 1
    public int getPlacedOrderCount() {
        return kitchen.getOrders().size();
    }

    public void startPreparing(int orderNumber) {
        findPlacedOrder(orderNumber).startPreparing();
    }

    public void markReady(int orderNumber) {
        findPlacedOrder(orderNumber).markReady();
    }

    public void serve(int orderNumber) {
        findPlacedOrder(orderNumber).serve();
    }

    // UC5 — View order status
    public String getOrderStatus(int orderNumber) {
        return findPlacedOrder(orderNumber).getStatus();
    }

    /** Memento: snapshot the order, apply the change, keep the snapshot only if the change worked. */
    private void recordChange(Runnable change) {
        OrderMemento before = builder.save();
        change.run();
        history.push(before);
    }

    private MenuItem createOrderItem(String itemName, List<String> addOns) {
        MenuItem item = findMenuItem(itemName);
        List<String> available = item.getAvailableAddOns();
        for (String addOn : addOns) {
            if (!available.contains(addOn)) {
                throw new IllegalArgumentException(addOn + " is not available for " + itemName);
            }
            item = applyAddOn(item, addOn);
        }
        return item;
    }

    private String placeOrder(PaymentStrategy payment) {
        String receipt = counter.placeOrder(builder.build(), payment);
        builder = new OrderBuilder();
        history = new OrderHistory();
        return receipt;
    }

    private MenuItem findMenuItem(String name) {
        for (MenuItem item : menu.getItems()) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Not on the menu: " + name);
    }

    private MenuItem applyAddOn(MenuItem item, String addOn) {
        return switch (addOn) {
            case "Extra Cheese" -> new ExtraCheese(item);
            case "Large Size" -> new LargeSize(item);
            default -> throw new IllegalArgumentException("Unknown add-on: " + addOn);
        };
    }

    private Order findPlacedOrder(int orderNumber) {
        List<Order> orders = kitchen.getOrders();
        if (orderNumber < 1 || orderNumber > orders.size()) {
            throw new IllegalArgumentException("No order #" + orderNumber);
        }
        return orders.get(orderNumber - 1);
    }
}
