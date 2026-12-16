package StatePattern;
import java.util.*;

// OrderContext class manages the Current State of the Order
class OrderContext{
    private OrderState currentState;

    public OrderContext(){
        this.currentState = new OrderPlacedState();
    }

    // Method to set a new State of Order
    public void setState(OrderState order) {
            this.currentState = order;
    }

    // Method to move the order to the next state
    public void next(){
        currentState.next(this);
    }

    //Method to cancel the order
    public void cancel(){
        currentState.cancel(this);
    }

    // Method to get the currentState of the order
    public String getCurrentState(){
        return currentState.getStateName();
    }




}

// OrderState interface defines the behaviour of the order state
interface OrderState{
    void next(OrderContext orderContext);
    void cancel(OrderContext orderContext);
    String getStateName();
}

// Concrete states for each stage of Order

//OrderPlacedState handles the behaviour when the order is placed
class OrderPlacedState implements OrderState{
    public void next(OrderContext orderContext) {
           orderContext.setState(new PreparingState());
           System.out.println("Order is now being Prepared");
    }
    public void cancel(OrderContext orderContext) {
        orderContext.setState(new CancelledState());
        System.out.println("Order is now being Cancelled");
    }
    public String getStateName() {
        return "ORDER_PLACED";
    }
}

//Preparing State handles the order when being prepared
class PreparingState implements OrderState{
    public void next(OrderContext orderContext) {
        orderContext.setState(new OrderOutForDelievery());
        System.out.println("Order is now Out For Delievery");
    }
    public void cancel(OrderContext orderContext) {
        orderContext.setState(new CancelledState());
        System.out.println("Order is now being Cancelled");
    }
    public String getStateName() {
        return "PREPARING";
    }
}

// OrderOutForDelievery state handles the order when out for Delievery

class OrderOutForDelievery implements OrderState{
    public void next(OrderContext orderContext) {
        orderContext.setState(new Delieverd());
        System.out.println("Order has been Delieverd");
    }
    public void cancel(OrderContext orderContext) {
        //orderContext.setState(new CancelledState());
        System.out.println("Order Cannot be Cancelled, as order is out for Delievery");
    }
    public String getStateName() {
        return "ORDER OUT FOR DELIVERY";
    }
}

// Delieveerd State Handles the order when Delieverd
class Delieverd implements OrderState{
    public void next(OrderContext orderContext) {
        System.out.println("Order has been Delieverd");
    }
    public void cancel(OrderContext orderContext) {
        System.out.println("Can't cancel a Delieverd Order");
    }
    public String getStateName() {
        return "DELIVERED";
    }
}

class CancelledState implements OrderState{
    public void next(OrderContext orderContext) {
        System.out.println("Cancelled Order cannot move to the next state");
    }
    public void cancel(OrderContext orderContext) {
        System.out.println("Order is already cancelled");
    }
    public String getStateName() {
        return "CANCELLED";
    }
}

public class StateDesignPattern {
    public static void main(String[] args) {
        OrderContext orderContext = new OrderContext();

        System.out.println("Current State of Order : " + orderContext.getCurrentState());

        orderContext.next();
        orderContext.next();
        orderContext.cancel();
        orderContext.next();
        orderContext.cancel();

        System.out.println("Final State of Order : " + orderContext.getCurrentState());


    }
}
