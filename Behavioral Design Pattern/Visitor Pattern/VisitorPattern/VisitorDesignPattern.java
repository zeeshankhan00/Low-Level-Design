package VisitorPattern;
import java.util.*;

// ========= Element Interface ===========
interface Item{
    void accept(ItemVisitor visitor);
}

// ==== Concrete Elements ========
class PhysicalProduct implements Item{
     String name;
     double weight;
    public PhysicalProduct(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}

class DigitalProduct implements Item{
     String name;
         int downloadSize;
    public DigitalProduct(String name, int downloadSize) {
        this.name = name;
        this.downloadSize = downloadSize;
    }

    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}

class GiftCard implements Item{
     String name;
     double amount;

    public GiftCard(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}

// ===== Visitor Interface ==========
interface ItemVisitor{
    void visit(PhysicalProduct physicalProduct);
    void visit(DigitalProduct digitalProduct);
    void visit(GiftCard giftCard);
}

// ====== Concrete Visitors ========

class InvoiceGenerator implements ItemVisitor{
    @Override
    public void visit(PhysicalProduct item) {
        System.out.println("Invoice: " + item.name + " - Shipping to customer");
    }
    @Override
    public void visit(DigitalProduct item) {
        System.out.println("Invoice: " + item.name + " - Email with download Link");
    }
    @Override
    public void visit(GiftCard item) {
        System.out.println("Invoice: " + item.name + " - Email with gift card");
    }
}

class ShippingCostVisitor implements ItemVisitor{
    @Override
    public void visit(PhysicalProduct item) {
        System.out.println("Shipping cost: " + item.name + " - ₹" + item.weight*10);
    }
    @Override
    public void visit(DigitalProduct item) {
        System.out.println(item.name + "- No Shipping Cost as Item is a digital item");
    }
    @Override
    public void visit(GiftCard item) {
        System.out.println("Gift card is delieverd via Email, no Shipping Cost needed");
    }
}



public class VisitorDesignPattern {
    public static void main(String[] args) {
        List<Item> items = new ArrayList<Item>();
        items.add(new PhysicalProduct("Iphone 17 Pro", 120));
        items.add(new DigitalProduct("Atomic Habits-Kindle Edition", 100));
        items.add(new GiftCard("Diwali_Bonus", 1000));

        ItemVisitor invoiceGenerator = new InvoiceGenerator();
        ItemVisitor shippingCostVisitor = new ShippingCostVisitor();

        for(Item item : items){
            item.accept(invoiceGenerator);
            item.accept(shippingCostVisitor);
            System.out.println(" ");
        }
    }
}
