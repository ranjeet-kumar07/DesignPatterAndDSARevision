package design_pattern.observer.good;

import design_pattern.observer.good.OrderService;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        orderService.addObserver(new EmailOrderObserver());
        orderService.addObserver(new InventoryOrderObserver());
        orderService.addObserver(new AnalyticLogsOrderObserver());

        orderService.placeOrder();
    }
}
