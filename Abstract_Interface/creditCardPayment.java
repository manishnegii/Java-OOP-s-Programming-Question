package Abstract_Interface;

public class creditCardPayment extends Payment {
    @Override
    public void makepayment(double amount) {
        validAmount(amount);
        System.out.println("Processing credit card payment: "+amount);
        status = "Sucess";
    }
}
