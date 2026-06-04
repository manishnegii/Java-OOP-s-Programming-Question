package Interface_implementation;

public class Main {
    public static void main(String[] args) {
    var payMethod = new UPI();
    var payMethod2 = new creditCard();
    payMethod.pay();
    payMethod2.pay();
    }
}
