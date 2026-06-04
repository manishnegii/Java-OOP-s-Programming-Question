package Composition_Class;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart{
    private List<CartItem> items = new ArrayList<>();

    public void addItem(String productId, int quantity){
        items.add(new CartItem(productId, quantity));
    }

    public void EmptyCart(){
        items.clear();
    }

    public void ViewCart(){
        for(CartItem it : items){
            System.out.println(it);
        }
    }
}

class CartItem {
    private final String productId;   //Why String? Because String is the safest universal format.
    private final int quantity;

    public CartItem(String productId, int quantity){
        this.productId=productId;
        this.quantity=quantity;
    }

    public String toString(){
        return "ProductID: "+productId+"Quantity: "+quantity;
    }
}

