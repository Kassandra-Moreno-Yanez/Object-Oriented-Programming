// The TVShows class extends the Media class and includes attributes specific to TV shows
public class TVShows extends Media {
    // private attributes specific to TVShows
    private String title;
    private String director;
    private String country;
    private String rating;
    private int seasons;
    private String description;

    // Constructor to initialize all attributes, including those from Media
    public TVShows(int ID, String title, String director, String country, int releaseYear, String rating, int seasons, String description) {
        super(ID, "TV Show", releaseYear);
        this.title = title;
        this.director = director;
        this.country = country;
        this.rating = rating;
        this.seasons = seasons;
        this.description = description;
    }

    // Getter and setter methods for each attribute
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getRating() {
        return rating;
    }
    public void setRating(String rating) {
        this.rating = rating;
    }
    public int getSeasons() {
        return seasons;
    }
    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    // Override the toString method to display TV show details
    @Override
    public String toString() {
        return "----------------------------------------\n" +
           "[TV Show] " + title + " (" + getReleaseYear() + ")\n" +
           "  ID:          " + getID() + "\n" +
           "  Director:    " + director + "\n" +
           "  Country:     " + country + "\n" +
           "  Rating:      " + rating + "\n" +
           "  Seasons:     " + seasons + "\n" +
           "  Description: " + description + "\n";
    }
}