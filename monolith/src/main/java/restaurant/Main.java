package restaurant;

import restaurant.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Console UI: reads choices and calls the Facade. No business logic lives here. */
public class Main {
    private static final RestaurantFacade restaurant = new RestaurantFacade();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printOptions();
            String choice = in.nextLine().trim();
            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                return;
            }
            try {
                handle(choice);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printOptions() {
        System.out.println();
        System.out.println("=== Restaurant Ordering ===");
        System.out.println("1. View menu");
        System.out.println("2. Add item");
        System.out.println("3. Remove item");
        System.out.println("4. Undo");
        System.out.println("5. View order");
        System.out.println("6. Pay and place order");
        System.out.println("7. Kitchen: update order status");
        System.out.println("8. View order status");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void handle(String choice) {
        switch (choice) {
            case "1" -> printItems(restaurant.getMenu());
            case "2" -> addItem();
            case "3" -> removeItem();
            case "4" -> {
                restaurant.undo();
                System.out.println("Last change undone.");
            }
            case "5" -> viewOrder();
            case "6" -> payAndPlace();
            case "7" -> updateStatus();
            case "8" -> System.out.println("Status: " + restaurant.getOrderStatus(readNumber("Order #: ")));
            default -> System.out.println("Unknown option.");
        }
    }

    private static void addItem() {
        String name = read("Item name: ");
        List<String> available = restaurant.getAddOnsFor(name);
        List<String> addOns = new ArrayList<>();
        if (!available.isEmpty()) {
            String prompt = "Add-ons (" + String.join(", ", available) + "; comma-separated, blank for none): ";
            for (String addOn : read(prompt).split(",")) {
                if (!addOn.isBlank()) {
                    addOns.add(addOn.trim());
                }
            }
        }
        restaurant.addItem(name, addOns);
        System.out.println("Added.");
    }

    private static void removeItem() {
        viewOrder();
        restaurant.removeItem(readNumber("Item # to remove: ") - 1);
        System.out.println("Removed.");
    }

    private static void viewOrder() {
        printItems(restaurant.getOrderItems());
        System.out.printf("Total: $%.2f%n", restaurant.getOrderTotal());
    }

    private static void payAndPlace() {
        viewOrder();
        String method = read("Pay by 1. Cash  2. Card: ");
        String receipt = switch (method) {
            case "1" -> restaurant.payByCash(Double.parseDouble(read("Cash amount: $")));
            case "2" -> restaurant.payByCard();
            default -> throw new IllegalArgumentException("Unknown payment option: " + method);
        };
        System.out.println(receipt);
        System.out.println("Your order # is " + restaurant.getPlacedOrderCount());
    }

    private static void updateStatus() {
        int orderNumber = readNumber("Order #: ");
        String action = read("1. Start preparing  2. Mark ready  3. Serve: ");
        switch (action) {
            case "1" -> restaurant.startPreparing(orderNumber);
            case "2" -> restaurant.markReady(orderNumber);
            case "3" -> restaurant.serve(orderNumber);
            default -> throw new IllegalArgumentException("Unknown action: " + action);
        }
        System.out.println("Order #" + orderNumber + " is now " + restaurant.getOrderStatus(orderNumber));
    }

    private static void printItems(List<MenuItem> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %-35s $%.2f%n", i + 1, items.get(i).getName(), items.get(i).getPrice());
        }
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static int readNumber(String prompt) {
        return Integer.parseInt(read(prompt));
    }
}
