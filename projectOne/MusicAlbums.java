

public class MusicAlbums extends Media {
    // private attributes specific to MusicAlbums
    private String title;
    private String artist;
    private long globalSells;
    private int tracks;
    private double duration;
    private String genre;

    // Constructor to initialize all attributes
    public MusicAlbums(int ID, int releaseYear, String artist, String title, long globalSells, int tracks, double duration, String genre) {
        super(ID, "Music Album", releaseYear);
        this.artist = artist;
        this.title = title;
        this.globalSells = globalSells;
        this.tracks = tracks;
        this.duration = duration;
        this.genre = genre;
    }

    // Getter and setter methods for each attribute
    public String getArtist() {
        return artist;
    }
    public void setArtist(String artist) {
        this.artist = artist;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public long getGlobalSells() {
        return globalSells;
    }
    public void setGlobalSells(long globalSells) {
        this.globalSells = globalSells;
    }
    public int getTracks() {
        return tracks;
    }
    public void setTracks(int tracks) {
        this.tracks = tracks;
    }
    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        this.duration = duration;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    // Override the toString method to display music album details
    @Override
    public String toString() {
        return "----------------------------------------\n" +
           "[Music Album] " + title + " (" + getReleaseYear() + ")\n" +
           "  ID:          " + getID() + "\n" +
           "  Artist:      " + artist + "\n" +
           "  Genre:       " + genre + "\n" +
           "  Tracks:      " + tracks + "\n" +
           "  Duration:    " + duration + " mins\n" +
           "  Global Sales:" + globalSells + "M\n";
    }
}