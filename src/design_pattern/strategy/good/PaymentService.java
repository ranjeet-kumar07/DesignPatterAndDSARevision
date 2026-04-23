package design_pattern.strategy.good;

public class PaymentService {
    PaymentStrategy paymentStrategy;
    public PaymentService(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }
    public void pay(double amount){
        paymentStrategy.payment(amount);
    }
}
