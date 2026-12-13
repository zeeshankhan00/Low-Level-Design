import java.util.*;

//Represents a Customizable burger Meal
class BurgerMeal{
    //Required Components
    private final String bunType;
    private final String patty;

    //optional components
    private final boolean cheese;
    private final List<String> toppings;
    private final String sides;
    private final String drink;

    //private constructor to force use BurgerBuilder
    private BurgerMeal(BurgerBuilder burgerBuilder){
        this.bunType = burgerBuilder.bunType;
        this.patty = burgerBuilder.patty;
        this.cheese = burgerBuilder.hascheese;
        this.toppings = burgerBuilder.toppings;
        this.sides = burgerBuilder.sides;
        this.drink = burgerBuilder.drink;
    }

    //to string
    public void getBurgerDetails(){
        System.out.println("Buger Ordered : Buntype "+ bunType + ",Patty : " + patty + ",Cheese : " + cheese + ",Toppings : " + toppings + ",Sides : " + sides + ",Drink : " + drink);
    }

    //Static Nested Builder class
    public static class BurgerBuilder{
        //Required Components
        private final String bunType;
        private final String patty;

        //optional components
        private  boolean hascheese;
        private  List<String> toppings;
        private  String sides;
        private  String drink;

        //builder constructor with required field
        public BurgerBuilder(String bunType,String patty){
            this.bunType = bunType;
            this.patty = patty;
        }

        //Method to set cheese
        public BurgerBuilder withCheese(boolean hascheese){
            this.hascheese = hascheese;
            return this;
        }

        //method to set toppings
        public BurgerBuilder withToppings(List<String> toppings){
            this.toppings = toppings;
            return this;
        }

        //methid to set sides
        public BurgerBuilder withSides(String sides){
            this.sides = sides;
            return this;
        }

        //method to set drink
        public BurgerBuilder withDrink(String drink){
            this.drink = drink;
            return this;
        }

        //build buger class
        public BurgerMeal build(){
            return new BurgerMeal(this);
        }
    }
}

public class BuilderPattern {


    public static void main(String[] args) {
        //creting required Burger
        BurgerMeal plainBurger = new BurgerMeal.BurgerBuilder("Wheat","Veg").build();
        //plainBurger.getBurgerDetails();

        BurgerMeal loadedBurger = new BurgerMeal.BurgerBuilder("Wheat","Veg")
                .withCheese(true)
                .withToppings(Arrays.asList("Vegetable","vegetable"))
                .withSides("fries")
                .withDrink("Diet Coke")
                .build();

        loadedBurger.getBurgerDetails();
    }
}
