package ProxyPattern;
import java.util.*;

interface VideoDownloader{
    String downloadVideo(String url);
}

// ======== RealVideoDownloader Class =========
class RealVideoDownloader implements VideoDownloader{
    @Override
    public String downloadVideo(String url) {
        System.out.println("Downloading video: " + url);
        return "Video Content from : " + url;
    }
}

// ===== Proxy With Cache ==========
class CachedVideoDownloader implements VideoDownloader{

    private RealVideoDownloader realVideoDownloader;
    private HashMap<String,String> cache;

    public CachedVideoDownloader() {
        this.realVideoDownloader = new RealVideoDownloader();
        this.cache = new HashMap<>();
    }
    @Override
    public String downloadVideo(String url) {

        if(cache.containsKey(url)){
            System.out.println("Video Content from cache: " + url);
            return cache.get(url);
        }

        System.out.println("Video not present in Cache , hence Downloading ......");
        String video = realVideoDownloader.downloadVideo(url);
        cache.put(url,video);
        System.out.println("Video Content from : " + video);
        return video;
    }
}
public class ProxyDesignPattern {
    public static void main(String[] args) {
        System.out.println("Video Downloading for User1");
        VideoDownloader cachecVideoDownloader = new CachedVideoDownloader();
        cachecVideoDownloader.downloadVideo("http://www.baidu.com");

        System.out.println("--------");

        System.out.println("Video Downloading for User2");
        cachecVideoDownloader.downloadVideo("http://www.baidu.com");
    }
}
