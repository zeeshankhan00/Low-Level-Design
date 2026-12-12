/*Synchronized Method
This is the simplest way to ensure thread safety. By synchronizing the method that creates the instance,
we can prevent multiple threads from creating separate instances at the same time. However, this approach can lead to
performance issues due to the overhead of synchronization.

What synchronized keyword does?
The synchronized keyword ensures that only one thread at a time can execute the getInstance() method.
This prevents multiple threads from entering the method simultaneously and creating multiple instances.
*/

class SyncronizedSingleton{
    private static SyncronizedSingleton instance;

    private SyncronizedSingleton(){
        // creating a private constructor so that its object doesn't create its new instance
    }

    public static synchronized SyncronizedSingleton getInstance(){
         if(instance== null){
             instance = new SyncronizedSingleton();
         }
         return instance;
    }
}
public class SyncronizedLazyLoading {
    public static void main(String[] args) {

    }
}
