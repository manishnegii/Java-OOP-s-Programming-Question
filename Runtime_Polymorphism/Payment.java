package Runtime_Polymorphism;

public class Payment {
    protected String Status = "PENDING";

    public void makePayment(double amount){
        System.out.println("Payment Has Done of amount:"+amount);
        Status = "Sucess";
    }

}
class creditcardPayment extends Payment {
    @Override
    public void makePayment(double amount){
        System.out.println("Payment has done by Credit Card of Amount:"+amount);
        Status= "Sucess";
    }
}
