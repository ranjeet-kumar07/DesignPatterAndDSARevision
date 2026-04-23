package design_pattern.observer.good;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    List<Orderobserver> orderobserverList = new ArrayList<>();

    public void addObserver(Orderobserver orderobserver){
        orderobserverList.add(orderobserver);
    }
    public void removeObserver(Orderobserver orderobserver){
        orderobserverList.remove(orderobserver);
    }

    public void placeOrder(){
        System.out.println("order placed");

        for(Orderobserver orderobserver : orderobserverList){
            orderobserver.onOrderPlaced();
        }
    }
}
