package AdapterPattern;

import java.util.*;

// Target interface : standard interface expected by Checkout Service
interface PaymentGateway{
    void pay(String orderId,double amount);
}

// Concrete implementation for PaymentGateway for PayU
class PayUGateway implements PaymentGateway {
    @Override
    public void pay(String orderId,double amount) {
          System.out.println("Paid Rs." + amount + " using PayU for order: " + orderId);
    }
}

// Adaptee :
// An existing class with an incompatible interface
class RazorpayAPI{
    public void makePayment(String orderId,double amount){
        System.out.println("Paid Rs." + amount + " using RazorPay for order: " + orderId);
    }
}

//Adapter class
//Allows RazorpayAPi to use PaymentGateway interface to process checkout
class RazorpayAdapter implements PaymentGateway {
    private RazorpayAPI razorpayAPI;
    public RazorpayAdapter(){
        this.razorpayAPI = new RazorpayAPI();
    }

    public void pay(String orderId,double amount){
        razorpayAPI.makePayment(orderId,amount);
    }
}

// Client class
// Using Payment Gateway to process checkout
class CheckoutService{
    private PaymentGateway paymentGateway;

    public CheckoutService(PaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway;
    }

    public void checkout(String orderId, double amount){
        paymentGateway.pay(orderId, amount);
    }
}

public class AdapterPatternPaymentGateway {
    public static void main(String[] args) {
        CheckoutService checkoutService
                = new CheckoutService(new PayUGateway());
        checkoutService.checkout("9090",9000.0);

        CheckoutService checkoutService2 = new CheckoutService(new RazorpayAdapter());
        checkoutService2.checkout("9091",9000.0);
    }
}
