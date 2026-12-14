package DecoratorPattern;
import java.util.*;

// ===== Component Interface ======
interface Pizza{
    String getDescription();
    double getCost();
}

// Concrete Components implements Base Pizza
class PlainPizza implements Pizza{

    @Override
    public String getDescription(){
        return "Plain Pizza";
    }

    @Override
    public double getCost(){
        return 150.0;
    }
}

class MargheritaPizza implements Pizza{
    @Override
    public String getDescription(){
        return "Margherita Pizza";
    }
    @Override
    public double getCost(){
        return 250.0;
    }
}

// ================ Abstract Decorator ===================
// =========== Implements Pizza and Holds a reference of Pizza object

abstract class PizzaDecorator implements Pizza{
    protected Pizza pizza;
    public PizzaDecorator(Pizza pizza){
        this.pizza = pizza;
    }
}

// ======= Concrete Decorator Add Extra Cheese ==========
class ExtraCheese extends PizzaDecorator{
    public ExtraCheese(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription(){
        return "Extra Cheese";
    }
    @Override
    public double getCost(){
        return pizza.getCost() + 40.0;
    }
}

// ====== Concrete decorator Add Olives ==========
class Olives extends PizzaDecorator{
    public Olives(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription(){
        return "Olives";
    }
    @Override
    public double getCost(){
        return pizza.getCost() + 30.0;
    }
}

// ========== Concrete Decorator for StuffedPizza ============
class StuffedPizza extends PizzaDecorator{
    public StuffedPizza(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription(){
        return "Stuffed Pizza";
    }
    @Override
    public double getCost(){
        return pizza.getCost() + 50.0;
    }
}
public class DecoratorDesignPattern {
    public static void main(String[] args) {
        // Start with a Base Pizza

        Pizza myPizza = new MargheritaPizza();
        /*myPizza = new ExtraCheese(myPizza);
        myPizza = new Olives(myPizza);
        myPizza = new StuffedPizza(myPizza);*/

        System.out.println("Pizza Description: " + myPizza.getDescription());
        System.out.println("Pizza Cost: " + myPizza.getCost());
    }
}
