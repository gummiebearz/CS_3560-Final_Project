package restaurant;

import org.junit.jupiter.api.Test;
import restaurant.menu.MenuItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantFacadeTest {
    private final RestaurantFacade facade = new RestaurantFacade();

    private List<String> orderItemNames() {
        return facade.getOrderItems().stream().map(MenuItem::getName).toList();
    }

    @Test
    void getMenuReturnsAllSixItems() {
        assertEquals(6, facade.getMenu().size());
    }

    @Test
    void addItemAddsMenuItemToOrder() {
        facade.addItem("Burger", List.of());

        assertEquals(List.of("Burger"), orderItemNames());
    }

    @Test
    void addItemAppliesAddOns() {
        facade.addItem("Burger", List.of("Extra Cheese", "Large Size"));

        assertEquals(List.of("Burger + Extra Cheese + Large Size"), orderItemNames());
    }

    @Test
    void addItemThrowsForUnknownItem() {
        assertThrows(IllegalArgumentException.class, () -> facade.addItem("Pizza", List.of()));
    }

    @Test
    void addItemThrowsForUnknownAddOn() {
        assertThrows(IllegalArgumentException.class, () -> facade.addItem("Burger", List.of("Bacon")));
    }

    @Test
    void removeItemRemovesItemAtIndex() {
        facade.addItem("Burger", List.of());
        facade.addItem("Soda", List.of());

        facade.removeItem(0);

        assertEquals(List.of("Soda"), orderItemNames());
    }

    @Test
    void undoRestoresOrderBeforeLastChange() {
        facade.addItem("Burger", List.of());
        facade.addItem("Soda", List.of());

        facade.undo();

        assertEquals(List.of("Burger"), orderItemNames());
    }

    @Test
    void undoThrowsWhenNothingToUndo() {
        assertThrows(IllegalStateException.class, facade::undo);
    }

    @Test
    void failedRemoveDoesNotAddUndoStep() {
        facade.addItem("Burger", List.of());
        assertThrows(IllegalArgumentException.class, () -> facade.removeItem(5));

        facade.undo();

        assertEquals(List.of(), orderItemNames());
    }

    @Test
    void getOrderTotalSumsCurrentOrder() {
        facade.addItem("Burger", List.of("Extra Cheese"));
        facade.addItem("Soda", List.of());

        assertEquals(12.98, facade.getOrderTotal(), 0.001);
    }

    @Test
    void payByCashPlacesOrderAndStartsNewOne() {
        facade.addItem("Burger", List.of());

        String receipt = facade.payByCash(10.00);

        assertEquals("Paid $9.99 in cash. Change: $0.01", receipt);
        assertEquals(1, facade.getPlacedOrderCount());
        assertEquals(List.of(), orderItemNames());
    }

    @Test
    void payByCardPlacesOrder() {
        facade.addItem("Soda", List.of());

        assertEquals("Paid $1.99 by card", facade.payByCard());
        assertEquals(1, facade.getPlacedOrderCount());
    }

    @Test
    void kitchenActionsUpdateOrderStatus() {
        facade.addItem("Burger", List.of());
        facade.payByCard();

        facade.startPreparing(1);
        assertEquals("Preparing", facade.getOrderStatus(1));

        facade.markReady(1);
        assertEquals("Ready", facade.getOrderStatus(1));

        facade.serve(1);
        assertEquals("Served", facade.getOrderStatus(1));
    }

    @Test
    void getOrderStatusThrowsForUnknownOrderNumber() {
        assertThrows(IllegalArgumentException.class, () -> facade.getOrderStatus(1));
    }

    @Test
    void getAddOnsForReturnsAddOnsOfThatItem() {
        assertEquals(List.of("Extra Cheese", "Large Size"), facade.getAddOnsFor("Burger"));
        assertEquals(List.of("Large Size"), facade.getAddOnsFor("Soda"));
        assertEquals(List.of(), facade.getAddOnsFor("Cake"));
    }

    @Test
    void getAddOnsForThrowsForUnknownItem() {
        assertThrows(IllegalArgumentException.class, () -> facade.getAddOnsFor("Pizza"));
    }

    @Test
    void addItemRejectsAddOnNotAvailableForItem() {
        assertThrows(IllegalArgumentException.class, () -> facade.addItem("Soda", List.of("Extra Cheese")));
        assertEquals(List.of(), orderItemNames());
    }
}
