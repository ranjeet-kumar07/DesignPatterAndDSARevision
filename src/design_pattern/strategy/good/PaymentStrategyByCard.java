package design_pattern.strategy.good;

public class PaymentStrategyByCard implements PaymentStrategy{
    @Override
    public void payment(double amount){
        System.out.println("Paid "+ amount + " By card logic");
    }
}
