package CompositePattern;
import java.util.*;

//Interface for Item that needed to be added to cart
interface CartItem{
    double getPrice();
    void display(String indent);
}

//Product class implementing cart item
class Product implements CartItem{
    private String name;
    private double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }
    @Override
    public void display(String indent) {
        System.out.println(indent + "Product: " + name + " - ₹" + price);
    }
}

//ProductBundle class implementing CartItem
class ProductBundle implements CartItem{
    private String bundleName;
    private List<CartItem> items = new ArrayList<>();

    public ProductBundle(String bundleName){
        this.bundleName = bundleName;
    }

    public void addItem(CartItem item){
        items.add(item);
    }

    @Override
    public double getPrice() {
        double price = 0.0;

        for(CartItem item:items){
            price += item.getPrice();
        }
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "ProductBundle: " + bundleName);

        for(CartItem item:items){
            item.display(indent + " ");
        }
    }
}

public class CompositeDesignPattern {
    public static void main(String[] args) {
        //Individual Products

        CartItem book = new Product("Atomic Habits", 499.0);
        CartItem phone = new Product("Iphone 16 Pro", 150000.0);
        CartItem earbuds = new Product("Airpods Pro", 50000);
        CartItem charger = new Product("Type-C 20W charger", 12000.0);

        //Iphone Combo deal
        ProductBundle iphoneCombo = new ProductBundle("Iphone Essential Cmbo");
        iphoneCombo.addItem(phone);
        iphoneCombo.addItem(earbuds);
        iphoneCombo.addItem(charger);

        //School Kit Combo
        ProductBundle schoolKitBundle = new ProductBundle("School Kit");
        schoolKitBundle.addItem(new Product("NoteBook Pack", 150.0));
        schoolKitBundle.addItem(new Product("School Bag",500));
        schoolKitBundle.addItem(new Product("Tiffin",100));

        //Add everything to Cart
        List<CartItem> cart = new ArrayList<>();
        cart.add(book);
        cart.add(iphoneCombo);
        cart.add(schoolKitBundle);

        System.out.println("YOUR AMAZON CART:");
        double total = 0.0;
        for(CartItem item : cart){
            item.display(" ");
            total+= item.getPrice();
        }

        System.out.println("Total Price: " + total);



    }
}
