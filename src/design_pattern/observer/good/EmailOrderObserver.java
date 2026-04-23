package design_pattern.observer.good;

public class EmailOrderObserver implements Orderobserver{
    @Override
    public void onOrderPlaced(){
        System.out.println("sent mail");
    }
}
