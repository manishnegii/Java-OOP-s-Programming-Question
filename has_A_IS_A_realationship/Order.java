package has_A_IS_A_realationship;

public class Order {
    Customer customer;
    Payment payment;
    Product product;

    public Order(Customer customer,Payment payment,Product product){
        this.customer = customer;
        this.payment = payment;
        this.product = product;
    }

    public void orderInfo(){
        System.out.println("Customer Name: "+customer.getCustomerName());
        System.out.println("Product Name: "+product.getProductName()+ "Price: "+product.getPrice());
        System.out.println("Payment Method: "+payment.getPaymentMethod());
    }
}

class Customer{
    private String customerName;

    public Customer(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerName(){
        return customerName;
    }
}

class Payment{
    private String paymentMethod;

    public Payment(String paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod(){
        return paymentMethod;
    }
}

class Product{
    private String productName;
    private double price;

    public Product(String productName,double price){
        this.productName = productName;
        this.price = price;
    }

    public String getProductName(){
        return productName;
    }

    public double getPrice(){
        return price;
    }
}