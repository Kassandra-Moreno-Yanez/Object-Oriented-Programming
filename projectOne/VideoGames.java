// The VideoGames class extends the Media class and includes attributes specific to video games
public class VideoGames extends Media {
    // private attributes specific to VideoGames
    private String title;
    private String platform;
    private String genre;
    private String publisher;
    private double copiesSold;

    // Constructor to initialize all attributes, including those from Media
    public VideoGames(int ID, String title, String platform, int releaseYear, String genre, String publisher, double copiesSold) {
        super(ID, "Video Game", releaseYear);
        this.title = title;
        this.platform = platform;
        this.genre = genre;
        this.publisher = publisher;
        this.copiesSold = copiesSold;
    }

    // Getter and setter methods for each attribute
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getPlatform() {
        return platform;
    }
    public void setPlatform(String platform) {
        this.platform = platform;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public double getCopiesSold() {
        return copiesSold;
    }
    public void setCopiesSold(double copiesSold) {
        this.copiesSold = copiesSold;
    }

    // Override the toString method to display video game details
    @Override
    public String toString() {
        return  "----------------------------------------\n" +
           "[Video Game] " + title + " (" + getReleaseYear() + ")\n" +
           "  ID:          " + getID() + "\n" +
           "  Platform:    " + platform + "\n" +
           "  Genre:       " + genre + "\n" +
           "  Publisher:   " + publisher + "\n" +
           "  Copies Sold: " + copiesSold + "M\n";
    }
}