Design an order system , when order place , sent mail, update inventory and update logs



❓ What will change?
New notification types
SMS, Push notifications
New services (fraud detection, recommendations)
❓
What’s the problem?
Every new feature → modify this class ❌
Violates OCP ❌
Tight coupling ❌


Instead of:

“After placing order → call these methods”

Think:

“Order placed → WHO CARES about this event?”


🧩 Step 4 — Extract Observer
📂 OrderObserver.java
public interface OrderObserver {
void onOrderPlaced();
}

🧩 Step 5 — Create observers
public class EmailService implements OrderObserver {
public void onOrderPlaced() {
System.out.println("Email sent");
}
}
public class InventoryService implements OrderObserver {
public void onOrderPlaced() {
System.out.println("Inventory updated");
}
}

public class AnalyticsService implements OrderObserver {
public void onOrderPlaced() {
System.out.println("Analytics logged");
}
}

🧩 Step 6 — Refactor OrderService
import java.util.*;

public class OrderService {

    private List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void placeOrder() {
        System.out.println("Order placed");

        for (OrderObserver o : observers) {
            o.onOrderPlaced();
        }
    }
}

🧩 Step 7 — Use it
public class Main {
public static void main(String[] args) {

        OrderService orderService = new OrderService();

        orderService.addObserver(new EmailService());
        orderService.addObserver(new InventoryService());
        orderService.addObserver(new AnalyticsService());

        orderService.placeOrder();
    }
}

“Order placement triggers multiple independent actions like notifications and analytics.
To avoid tight coupling and allow extensibility, I decoupled the publisher from subscribers so that new behaviors can be added without modifying existing code.”