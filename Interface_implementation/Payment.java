package Interface_implementation;

public interface Payment{
    void pay();
}

class UPI implements Payment{
    public void pay(){
        System.out.println("Paid Via UPI");
    }
}

class creditCard implements Payment{
    public void pay() {
        System.out.println("Paid Via Credit Card");
    }
}



