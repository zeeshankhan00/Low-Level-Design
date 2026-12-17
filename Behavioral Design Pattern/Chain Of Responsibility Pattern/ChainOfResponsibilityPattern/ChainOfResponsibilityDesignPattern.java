package ChainOfResponsibilityPattern;
import java.util.*;

// Abstract class defining the SupportHandler
abstract class SupportHandler{
    protected SupportHandler nextHandler;
    //Method to set the next handler in the chain
    public void setNextHandler(SupportHandler nextHandler){
        this.nextHandler = nextHandler;
    }
    // abstract method to handle the request
    public abstract void handleRequest(String requestType);
}

// Concrete Handler for General Suppport
class GeneralSupportHandler extends SupportHandler{
    @Override
    public void handleRequest(String requestType) {
        System.out.println("General Support Processing Request .......");
        if(requestType.equalsIgnoreCase("general")){
            System.out.println("General Support : Handling general query");
        }
        else if (nextHandler != null){
            nextHandler.handleRequest(requestType);
        }
    }
}

//Concrete Handler for Billing Support
class BillingSupportHandler extends SupportHandler{
    @Override
    public void handleRequest(String requestType) {
        System.out.println("Billing Support Processing Request .......");
        if(requestType.equalsIgnoreCase("refund")){
            System.out.println("Billing Support : Handling Refund query");
        }
        else if (nextHandler != null){
            nextHandler.handleRequest(requestType);
        }
    }
}

// Concrete handler for Technical Support
class TechnicalSupportHandler extends SupportHandler{
    @Override
    public void handleRequest(String requestType) {
        System.out.println("Technical Support Processing Request .......");
        if(requestType.equalsIgnoreCase("technical")){
            System.out.println("Technical Support : Handling technical query");
        }
        else if (nextHandler != null){
            nextHandler.handleRequest(requestType);
        }
    }
}

// Concrete handler for Delievery Support
class DelieverySupportHandler extends SupportHandler{
    @Override
    public void handleRequest(String requestType) {
        System.out.println("DelieverySupport Processing Request .......");
        if(requestType.equalsIgnoreCase("delievery")){
            System.out.println("Delievery : Handling delievery query");
        }
        else if (nextHandler != null){
            nextHandler.handleRequest(requestType);
        }
        else{
            System.out.println("Delievery Support : No further Handling request found");
        }
    }
}
public class ChainOfResponsibilityDesignPattern {
    public static void main(String[] args) {
        SupportHandler generalSupport = new GeneralSupportHandler();
        SupportHandler billingSupport = new BillingSupportHandler();
        SupportHandler technicalSupport = new TechnicalSupportHandler();
        SupportHandler delieverySupport = new DelieverySupportHandler();

        generalSupport.setNextHandler(billingSupport);
        billingSupport.setNextHandler(technicalSupport);
        technicalSupport.setNextHandler(delieverySupport);


        generalSupport.handleRequest("refund");
        generalSupport.handleRequest("delievery");
        generalSupport.handleRequest("unknown");
    }


}
