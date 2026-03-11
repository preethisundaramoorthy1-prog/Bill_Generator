import billing.*;

import java.util.*;

public class Main {
    public static ProductList createRepo() {
            Product pasta = new Product("Pasta", 50, 2);
            Product maggie = new Product("Maggie", 40, 3);
            Product milk = new Product("Milk", 25, 5);
            Product bread = new Product("Bread", 35, 2);
            Product biscuits = new Product("Biscuits", 30, 3);

            ProductList productList = new ProductList();
            productList.addProduct(pasta);
            productList.addProduct(maggie);
            productList.addProduct(milk);
            productList.addProduct(bread);
            productList.addProduct(biscuits);

            return productList;
        }
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        ProductList productList=createRepo();
        Cart c = new Cart();
        while(true){
            System.out.println("Enter product Id: ");
            int proId = sc.nextInt();
            System.out.println("Enter Quantity: ");
            int quantity = sc.nextInt();
            if(productList.isValidCode(proId)){
                c.addItem(proId,quantity);
            }
            else{
                System.out.println("Invalid code");
            }
            System.out.println("choose Generate bill(n) / Continue(y)");
            char repeat = sc.next().charAt(0);
            if(repeat=='n'){
                break;
            }
            System.out.println(c);
            Bill b1 = new Bill(c.getCartItems(),productList);
            b1.calculateTotal();
            System.out.println(b1.getTotalAmt());
            b1.generateBill();
        }

    }
}
