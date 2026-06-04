package Abstract_Interface;

public class Main {
    public static void main(String[] args){
        Payment pay = new creditCardPayment();
        pay.makepayment(1500);
        System.out.println(pay.getpaymentStatus());
    }
}
