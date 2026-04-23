package design_pattern.strategy.good;

public class Main {
    public static void main(String[] args){
        PaymentService paymentService = new PaymentService(new PaymentStrategyByCard());
        paymentService.pay(443);
    }
}

//“The payment logic varies by type and is expected to grow.
//Instead of using conditional logic, I extracted the varying behavior into a strategy interface and delegated execution to concrete implementations.
//This improves extensibility and adheres to OCP.”