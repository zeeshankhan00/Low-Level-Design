/* In Lazy Loading, the Singleton instance is created only when it's needed - the first time the getInstance() method is called.

Real-World Analogy: Coffee Machine
Imagine a coffee machine that only brews coffee when you press the button. It doesn't waste energy or resources until you actually want a cup. Similarly, lazy loading creates the Singleton instance only when it's requested.*/

class LazySingleton
{
   //object declaration
    private static LazySingleton instance;
    private LazySingleton(){
        //creating a private constructor so that its object doesn't create its new Instance
    }

    // Method to create a new Instance
    public static LazySingleton getInstance(){

        // check if the instance is already created
        if(instance == null){
            // if not then create a new Instance
            instance = new LazySingleton();
        }
       // else return the created isntance
        return instance;
    }

}
public class LazyLoading {
    public static void main(String[] args) {
   System.out.println(LazySingleton.getInstance());
   System.out.println(LazySingleton.getInstance());
    }
}
