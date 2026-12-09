# Final Project

## Monolith application - Restaurant Ordering

A small counter-service restaurant needs a simple console system. Customers build, pay for and place the order, and the kitchen updates its status intil it's served.

### Functional requirements

1. View menu (entree, drinks, desserts) (Factory Method)
2. Add items to an order, with optional add-ons (extra cheese, large size) (Decorator pattern)
3. Remove an item, undo the last action (Memento pattern)
4. View order summary and total
5. Pay by cash or card, then place the order (Memento pattern)
6. Kitchen is notified when an order is placed (Observer pattern)
7. Kitchen moves the order through Placed -> Preparing -> Ready -> Served (State pattern)
8. Invalid status changes are rejected (e.g Served -> Preparing)

### Non-function

- One deployable app (runnable JAR), console UI
- Data kept in memory to keep it minimal
- Unit tests + acceptance tests in JUnit 5

### Use cases

| # | Use Case | Actor | Pattern(s) |
| --- | ---------- | ------- | ------------ |
| 1 | View menu | Customer | Factory Method |
| 2 | Build order (add/customize/remove/undo) | Customer | Builder, Decorator, Memento |
| 3 | Pay and place order | Customer | Strategy, Observer |
| 4 | Update order status | Kitchen | State, Observer |
| 5 | View order status | Customer | State |
| - | All requests go through one entry point | - | Facade |

## Distributed application
