package design_pattern.observer.bad;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.placeorder();
    }
}
