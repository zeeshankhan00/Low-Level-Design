package MediatorPattern;
import java.util.*;

// Mediator Interface
interface DocumentSessionManager{
    void broadCastChange(String change, User sender);
    void join(User user);
}

// Concrete Mediator Class
class CollaborativeDocument implements DocumentSessionManager{
    private List<User> users = new ArrayList<>();
    @Override
    public void broadCastChange(String change, User sender) {
        for(User user : users){
            if(user != sender)
            user.receiveChange(change, sender);
        }
    }
    @Override
    public void join(User user) {
        users.add(user);
    }
}

// User class
class User{
    protected String name;
    protected DocumentSessionManager mediator;

    public User(String name, DocumentSessionManager mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    // Method for users to make a change
    public void makeChange(String change){
        System.out.println(name + " made change in the document : " + change);
        mediator.broadCastChange(change, this);
    }

    // method to receive change from other user
    public void receiveChange(String change, User sender){
        System.out.println(name + " saw change from " + sender.name + ": \"" + change + "\"");
    }
}

public class MediatorDesignPattern {
    public static void main(String[] args) {
        CollaborativeDocument doc =  new CollaborativeDocument();

        // creating users
        User alice = new User("alice",doc);
        User bob = new User("bob",doc);
        User charlie = new User("charlie",doc);

        doc.join(alice);
        doc.join(bob);
        doc.join(charlie);

        alice.makeChange("Ghante ka Badshan......");
        bob.makeChange("Darr nhi Dehsat hoon.........");
    }
}
