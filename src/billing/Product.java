package billing;

public class Product {

    private static int lastGeneratedId = 1;

    private final int id;
    private String name;
    private float price;
    private int quantity;

    public Product(String name, float price, int quantity) {
        this.id = lastGeneratedId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        lastGeneratedId++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Product:" + "\nid:" + id +"\nname:" + name + "\nprice:" + price + "\nquantity:" + quantity +"\n";
    }
}


