/*This is a highly efficient way to implement the Singleton pattern. It uses a static inner helper
class to hold the Singleton instance. The instance is created only when the inner
class is loaded, which happens only when getInstance() is called for the first time.

Explanation
The Singleton instance is not created until getInstance() is called.
The static inner class (Holder) is not loaded until referenced, thanks to Java's class loading mechanism.
It ensures thread safety, lazy loading, and high performance without synchronization overhead.
*/


class Singleton{
    //private static Singleton instance;

    private Singleton(){

    }

    private static class SingletonHolder{
        private static final Singleton Instance = new Singleton();
    }

    public static Singleton getInstance(){
        return SingletonHolder.Instance;
    }
}

public class BillPughSingleton {
    public static void main(String[] args) {

    }
}
