// The Movie class extends the Media class and includes attributes specific to movies 
public class Movie extends Media {
    // private attributes specific to Movies
    private String title;
    private String director;
    private String country;
    private String rating;
    private int duration;
    private String description;

    // Constructor to initialize all attributes, including those from Media
    public Movie(int ID, String title, String director, String country, int releaseYear, String rating, int duration, String description) {
        super(ID, "Movie", releaseYear);
        this.title = title;
        this.director = director;
        this.country = country;
        this.rating = rating;
        this.duration = duration;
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
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    // Override the toString method to display movie details
    @Override
    public String toString() {
        return "----------------------------------------\n" +
           "[Movie] " + title + " (" + getReleaseYear() + ")\n" +
           "  ID:          " + getID() + "\n" +
           "  Director:    " + director + "\n" +
           "  Country:     " + country + "\n" +
           "  Rating:      " + rating + "\n" +
           "  Duration:    " + duration + " mins\n" +
           "  Description: " + description + "\n";
    }
}