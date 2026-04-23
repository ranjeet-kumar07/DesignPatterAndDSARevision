package design_pattern.strategy.bad;

public class Main {
    public static void main(String[] args){
        PaymentService paymentService = new PaymentService();

        paymentService.payment("CARD",456);
        paymentService.payment("UPI",980);
    }
}
