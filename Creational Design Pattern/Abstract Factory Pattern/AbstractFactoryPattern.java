/*
* The Abstract Factory Pattern is a creational design pattern that provides an interface for creating families of related or dependent objects without specifying their concrete classes.

In simpler terms:
You use it when you have multiple factories, each responsible for producing objects that are meant to work together.
When Should You Use It?
Use of the Abstract Factory Pattern is appropriate in the following scenarios:
When multiple related objects must be created as part of a cohesive set (e.g., a payment gateway and its corresponding invoice generator).
When the type of objects to be instantiated depends on a specific context, such as country, theme, or platform.
When client code should remain independent of concrete product classes.
When consistency across a family of related products must be maintained (e.g., a US payment gateway paired with a US-style invoice).
*/

import java.util.*;

// ===== Interfaces ======
interface PaymentGateway{
    void processPayment(double anoumt);
}
interface Invoice{
    void generateInvoice();
}

// === India Implementation ====
class RazorpayGateway implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.println("Razorpay Payment : ₹"+amount);
    }
}
class PayUGateway implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.println("PayU Payment : ₹"+amount);
    }
}

class GSTInvoice  implements Invoice{
    @Override
    public void generateInvoice() {
        System.out.println("GST Invoice for India.");
    }
}

// ==== USA Implementation =====
class PaypalGateway implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal Payment : $"+amount);
    }
}
class StripeGateway implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.println("Stripe Payment : $"+amount);
    }
}
class USInvoice  implements Invoice{
    @Override
    public void generateInvoice() {
        System.out.println("US Invoice for US.");
    }
}

// === ABSTRACT FACTORY ====
interface RegionFactory{
    PaymentGateway createPaymentGateway(String gatewayType);
    Invoice generateInvoice();
}

// === Concrete Factory =====
class IndiaFactory implements RegionFactory{
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if("razorpay".equalsIgnoreCase(gatewayType)){
            return new RazorpayGateway();
        } else if ("payU".equalsIgnoreCase(gatewayType)) {
            return new PayUGateway();
        }

        throw new IllegalArgumentException();
    }
    @Override
    public Invoice generateInvoice() {
        return new GSTInvoice();
    }
}

class USFactory implements RegionFactory{
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if("paypal".equalsIgnoreCase(gatewayType)){
            return new PaypalGateway();
        } else if ("stripe".equalsIgnoreCase(gatewayType)) {
            return new StripeGateway();
        }
        throw new IllegalArgumentException();
    }
    @Override
    public Invoice generateInvoice() {
        return new USInvoice();
    }
}

// ===== CheckoutService ======
class CheckoutService{
    private PaymentGateway paymentGateway;
    private Invoice invoice;
    private String gatewayType;

    public CheckoutService(RegionFactory regionFactory, String gatewayType){
        this.gatewayType = gatewayType;
        this.paymentGateway = regionFactory.createPaymentGateway(gatewayType);
        this.invoice = regionFactory.generateInvoice();
    }

    public void completeOrder(double amount){
        paymentGateway.processPayment(amount);
        invoice.generateInvoice();
    }
}

public class AbstractFactoryPattern {
    public static void main(String[] args) {
       // using Razorpay in India
        CheckoutService indiaCheckout = new CheckoutService(new IndiaFactory(), "razorpay");
        indiaCheckout.completeOrder(10000);

        System.out.println("-------------");

        CheckoutService usCheckout = new CheckoutService(new USFactory(), "paypal");
        usCheckout.completeOrder(100);
    }
}
