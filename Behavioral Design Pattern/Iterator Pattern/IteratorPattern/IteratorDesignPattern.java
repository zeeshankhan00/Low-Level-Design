package IteratorPattern;
import java.util.*;

// ============== Video Class representing a single video =========

class Video{
    private String title;

    public Video(String title){
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

// === Playlist iterator ===
// (acts as contract for collections that are iterable)

interface Playlist{
    Iterator createIterator();
}

// ========= Youtube Playlist Class (Aggregate) ==============
class YoutubePlaylist implements Playlist{
    private List<Video> videos = new ArrayList<>();

    //Method to add videos to playlist
    public void addVideo(Video video){
        videos.add(video);
    }

    //Method to expose internal video List
//    public List<Video> getVideos(){
//        return videos;
//    }

    public Iterator createIterator(){
        return new YoutubePlaslistVideos(videos);
    }
}
// ======== Iterator Interface ===========
interface Iterator{
    boolean hasNext();
    Video next();
}

// ======== Concrete Iterator Class ============
class YoutubePlaslistVideos implements Iterator{
    private List<Video> videos;
    private int position;

    public YoutubePlaslistVideos(List<Video> videos){
        this.videos = videos;
        this.position = 0;
    }

    // Check if more videos are left to iterate
    @Override
    public boolean hasNext() {
        return position < videos.size();
    }

    // If there are videos left, then return the next video
    @Override
    public Video next() {
        return hasNext() ? videos.get(position++) : null;
    }
}

// ======== Main Method (Client Code) ============
public class IteratorDesignPattern {
    public static void main(String[] args) {

        // create a Playlist and add videos
        YoutubePlaylist playlist = new YoutubePlaylist();
        playlist.addVideo(new Video("KING"));
        playlist.addVideo(new Video("Avengers DommsDay"));
        playlist.addVideo(new Video("Dune 3"));

//        Iterator playlistIteraor = new YoutubePlaslistVideos(playlist.getVideos());

        // Instead of which Iterator Algo (YoutubePlayListVideos) to use we just need to creat the iterator, everything
        // else needs to be encapsulated

        Iterator playlistIteraor = playlist.createIterator();

        while(playlistIteraor.hasNext()){
            System.out.println("Video : "+playlistIteraor.next().getTitle());
        }


    }
}
