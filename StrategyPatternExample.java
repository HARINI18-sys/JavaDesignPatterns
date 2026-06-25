interface PaymentStrategy{
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy{
    public void pay(int amount){
        System.out.println("Paid Rs."+amount+" using Credit Card");
    }
}

class UPIPayment implements PaymentStrategy{
    public void pay(int amount){
        System.out.println("Paid Rs."+amount+" using UPI");
    }
}

class ShoppingCart{
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy){
        this.strategy=strategy;
    }

    public void checkout(int amount){
        strategy.pay(amount);
    }
}

public class StrategyPatternExample{
    public static void main(String[] args){
        ShoppingCart cart=new ShoppingCart();

        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(1000);

        cart.setPaymentStrategy(new UPIPayment());
        cart.checkout(500);
    }
}
