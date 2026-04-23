package design_pattern.observer.bad;

public class OrderService {

    public void placeorder(){
        System.out.println("order is placed");

        sentEmail();
        updateInventory();
        logAnalytics();
    }

    public void sentEmail(){
        System.out.println("sent mail");
    }

    public void updateInventory(){
        System.out.println("update  inventory");
    }

    public void logAnalytics(){
        System.out.println("Analytics  logs");
    }
}
