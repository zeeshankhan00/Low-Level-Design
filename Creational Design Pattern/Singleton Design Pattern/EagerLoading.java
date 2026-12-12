//Class Implementing Eager loading
/*Real-World Analogy: Fire Extinguisher in a Building
A fire extinguisher is always present, even if a fire never occurs. Similarly, eager loading creates the Singleton instance upfront, just in case it's needed.*/
class EagerSingleton{
    private static final EagerSingleton instance = new EagerSingleton();

    //private constructor
    private EagerSingleton(){
    // Declaring it private prvents its objects to create a new keyword
    }

    // Method to get the instance of the class;
    public static EagerSingleton getInstance(){
        return instance; // Always return the same instance
    }


}
public class EagerLoading{
 public static void main(String[] args){
     System.out.println(EagerSingleton.getInstance());
 }
}