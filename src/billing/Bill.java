package billing;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.*;
public class Bill {
    private int billId;
    private float totalAmt;
    private Map<Integer,Integer> CartItems;
    private ProductList product;
    public Bill(Map<Integer,Integer> cartItems,ProductList product){
        this.CartItems=cartItems;
        this.product=product;
    }
    public float getTotalAmt(){
        return  totalAmt;
    }
    public void calculateTotal(){
        int total =0;
        for(int i : CartItems.keySet()){
            Product  p =product.getProductById(i);
            total+=p.getPrice()*CartItems.get(i);
        }
        this.totalAmt=total;
    }
    public void generateBill(){
        System.out.println("+----------------------------+");
        System.out.println("+       KEERTHI STORES       +");
        System.out.println("+----------------------------+");
        System.out.println("T - Nagar , chennai- 2345678");
        System.out.println("Billno: "+this.billId);
        System.out.println("Date: "+ LocalDateTime.now());
        System.out.println("+----------------------------+");
        System.out.println("Item   |   Price   |   Qty   |   Subtotal");
        for(int i : CartItems.keySet()){
            Product p = product.getProductById(i);
            System.out.printf("%5s  | %5.2f | %3d | %5.2f \n",p.getName(), p.getPrice() , CartItems.get(i), p.getPrice()*CartItems.get(i));

        }
        System.out.println("+------------------------+");
        System.out.println("Total :"+this.totalAmt);
        System.out.println("+------------------------+");
    }
}
