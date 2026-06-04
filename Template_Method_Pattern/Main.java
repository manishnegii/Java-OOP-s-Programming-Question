package Template_Method_Pattern;

public class Main {
    public static void main(String[] args){
//        var csv = new csvdataProcessor();
//        csv.process();
//
//        var xml = new xmldataProcessor();
//        xml.process();

     var pay = new upiPayment();
     pay.processPayment();
    }
}
