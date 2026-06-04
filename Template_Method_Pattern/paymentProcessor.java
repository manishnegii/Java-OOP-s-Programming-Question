package Template_Method_Pattern;

abstract class paymentProcessor {

    public void processPayment(){
        validateDetails();
        authenticateUser();
        pay();
        generateReceipt();
        sendConfirmation();
    }

    protected abstract void validateDetails();
    protected abstract void authenticateUser();
    protected abstract void pay();

    public void generateReceipt(){
        System.out.println("Receipt has been generated");
    }
    public void sendConfirmation(){
        System.out.println("Payment confirmation has been sent");
    }
}

class upiPayment extends paymentProcessor{
    @Override
    public void validateDetails(){
        System.out.println("Validated Details");
    }

    @Override
    protected void authenticateUser() {
        System.out.println("Authenticate User");
    }

    @Override
    protected void pay() {
        System.out.println("Payment Has Done using UPI");
    }
}
