package has_A_IS_A_realationship;

public class Main {
    public static void main(String[] args){

//        var d = new Doctor("Dr.Manish","28");
//        d.specialization= "Cardiologist";
//        d.DoctorInfo();
//
//        var pt = new Patient("SpongBOB","32");
//        pt.disease= "fever";
//        pt.patientInfo();


        var customer = new Customer("David");
        var product = new Product("Laptop",95000.50);
        var payment = new Payment("CreditCard");

        var order1 = new Order(customer,payment,product);
        order1.orderInfo();


    }
}
