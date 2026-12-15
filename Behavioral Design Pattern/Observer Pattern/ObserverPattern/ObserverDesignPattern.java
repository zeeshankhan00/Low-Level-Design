package ObserverPattern;
import java.util.*;

// Observer Interface
interface Subscriber{
    void update(String videoTitle);
}

// Concrete Observer : Email
class EmailSubscriber implements Subscriber{
    private String Email;

    public EmailSubscriber(String Email){
        this.Email = Email;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Email Sent to : "+Email + " Video Uploaded : "+videoTitle);
    }
}

// Concrete Observer : Mobile App
class MobileSubscriber implements Subscriber{
    private String Mobile;
    public MobileSubscriber(String Mobile){
        this.Mobile = Mobile;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Mobile Sent to : "+Mobile + " Video Uploaded : "+videoTitle);
    }
}

// Subject Interface
interface  Channel{
    void subscribe(Subscriber subscriber);
    void unsubscribe(Subscriber subscriber);
    void notifySubscribers(String videoTitle);
}

// Concrete Subject : YoutubeChannel
class YouTubeChannel implements Channel{
    private List<Subscriber> subscribers = new ArrayList<>();
    private String channel;

    public YouTubeChannel(String channel){
        this.channel = channel;
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for(Subscriber subscriber : subscribers){
            subscriber.update(videoTitle);
        }
    }

    // Simulates Video upload and triggers notifications
    public void uploadVideo(String videoTitle){
        System.out.println("Channel : "+ channel +" Uploaded Video : "+videoTitle);
        notifySubscribers(videoTitle);
    }
}
public class ObserverDesignPattern {
    public static void main(String[] args) {
        YouTubeChannel tuf = new YouTubeChannel("TakeUForward");

        //Add Subscribers
        tuf.subscribe(new EmailSubscriber("Zymshan"));
        tuf.subscribe(new MobileSubscriber("Firoz"));

        tuf.uploadVideo("KING");
    }
}
