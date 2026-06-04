package Composition_Class;

import java.util.*;

public class Order {
    private final int id;
    private final List<OrderItem> items = new ArrayList<>();

    public Order(int id){
        this.id = id;
    }

    public void addItem(String productName,int quantity, double price){
        items.add(new OrderItem(productName,quantity,price));
        System.out.println("Item has been added");
    }

    public double getTotalItem(){
        return items.stream().mapToDouble(OrderItem::getTotalPrice).sum();
    }

    public void cancelOrder(){
        items.clear();
        System.out.println("Item has been Cancelled");
    }

    public void orderDetails(){
        System.out.println("Order Id: "+id);
        for(OrderItem it : items){
            System.out.println(it);
        }
    }
}

class OrderItem {
    private final String productName;
    private final int quantity;
    private final double price;

    public OrderItem(String productName, int quantity, double price){
        this.productName=productName;
        this.quantity=quantity;
        this.price=price;
    }

    public double getTotalPrice(){
        return quantity*price;
    }

    public String toString(){
        return productName+" Qty: "+quantity+" TotalPrice: "+getTotalPrice();
    }
}
