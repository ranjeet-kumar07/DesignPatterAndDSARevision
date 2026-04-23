package design_pattern.strategy.bad;

public class PaymentService {
    public void payment(String type,double amount){

        if(type.equals("CARD")){
            System.out.println("Paid "+ amount + " Using Credit Card Logic");
        }else if(type.equals("UPI")){
            System.out.println("Paid "+ amount + " Using UPI Logic");
        }else if(type.equals("WALLET")){
            System.out.println("Paid "+ amount + " Using Wallet Logic");
        }else {
            throw new IllegalArgumentException("Invalid payment type");
        }
    }
}
