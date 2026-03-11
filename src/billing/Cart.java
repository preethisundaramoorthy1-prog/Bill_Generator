package billing;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    Map<Integer,Integer>CartItems ;
    public Cart(){
        CartItems = new HashMap<Integer,Integer>();
    }
    public void addItem(int productCode,int quantity){
        CartItems.put(productCode,quantity);
    }
    public void removeItem(int productCode){
        CartItems.remove(productCode);
    }

    public Map<Integer, Integer> getCartItems() {
        return CartItems;
    }
}
