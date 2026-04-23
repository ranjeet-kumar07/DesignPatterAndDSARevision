package design_pattern.observer.good;

public class InventoryOrderObserver implements Orderobserver {
    @Override
    public void onOrderPlaced(){
        System.out.println("inventory updated");
    }
}
