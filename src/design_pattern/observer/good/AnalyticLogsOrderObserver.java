package design_pattern.observer.good;

public class AnalyticLogsOrderObserver implements Orderobserver{
    @Override
    public void onOrderPlaced(){
        System.out.println("Added anaytics logs");
    }
}
