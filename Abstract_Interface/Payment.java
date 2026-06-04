package Abstract_Interface;

abstract class Payment implements Refundable {
    protected String status="PENDING";

    //accessed by all payments
    protected void validAmount(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid payment amount");
        }
    }

    @Override
    public String getpaymentStatus(){
        return status;
    }

    public abstract void makepayment(double amount);
}
