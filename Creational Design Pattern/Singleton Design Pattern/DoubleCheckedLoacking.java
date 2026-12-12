/*
Double-Checked Locking
This is a more efficient way to achieve thread safety. The idea is to check if the instance is null before acquiring the lock. If it is, then we synchronize the block and check again. This reduces the overhead of synchronization after the instance has been created.
volatile keyword ensures changes made by one thread are visible to others. Without volatile, one thread might create the Singleton instance, but other threads may not see the updated value due to caching. volatile ensures that the instance is always read from the main memory, so all threads see the most up-to-date version.

*/

class Singelton{
    private static volatile Singelton instance;

    private Singelton(){

    }

    public static Singelton getInstance(){
        if(instance == null){
            synchronized (Singelton.class){
                if(instance == null){
                    instance = new Singelton();
                }
            }
        }
        return instance;
    }
}

public class DoubleCheckedLoacking {
    public static void main(String[] args) {

    }
}
