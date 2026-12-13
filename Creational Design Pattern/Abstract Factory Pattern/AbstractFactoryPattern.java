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
