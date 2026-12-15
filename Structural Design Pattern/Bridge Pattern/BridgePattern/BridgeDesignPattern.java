package BridgePattern;
import java.util.*;

// ======= Implementor Interface =======
interface VideoQuallity{
    void load(String title);
}

// ============= Concrete Implementor ============

class HDVideoQuallity implements VideoQuallity{
    @Override
    public void load(String title) {
        System.out.println("Streaming : "+title + " in HD Quality");
    }
}

class SDVideoQuallity implements VideoQuallity{
    @Override
    public void load(String title) {
        System.out.println("Streaming : "+title + " in SD Quality");
    }
}

class UltraHDVideoQuallity implements VideoQuallity{
    @Override
    public void load(String title) {
        System.out.println("Streaming : "+title + " in Ultra HD Quality");
    }
}

// ========= Abstraction ===========
abstract class VideoPlayer{
    protected VideoQuallity videoQuallity;

    public VideoPlayer(VideoQuallity videoQuallity){
        this.videoQuallity = videoQuallity;
    }

    public abstract void play(String title);
}

// ===== Refined Abstraction =======
class WebPlayer extends VideoPlayer{
    public WebPlayer(VideoQuallity videoQuallity){
        super(videoQuallity);
    }
    @Override
    public void play(String title) {
        System.out.println("WebPlatform : ");
        videoQuallity.load(title);
    }
}

class MobilePlayer extends VideoPlayer{
    public MobilePlayer(VideoQuallity videoQuallity){
        super(videoQuallity);
    }
    @Override
    public void play(String title) {
        System.out.println("MobilePlatform : ");
        videoQuallity.load(title);
    }
}

class SmartTVPlayer extends VideoPlayer{
    public SmartTVPlayer(VideoQuallity videoQuallity){
        super(videoQuallity);
    }

    @Override
    public void play(String title) {
        System.out.println("SmartTVPlatform : ");
        videoQuallity.load(title);
    }
}

public class BridgeDesignPattern {
    public static void main(String[] args) {
        VideoPlayer smartTVPlayer = new SmartTVPlayer(new HDVideoQuallity());
        smartTVPlayer.play("KING");
    }
}
