import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;

public class Manager {
    // ArrayList holding all media
    private final ArrayList<Media> mediaCollection;

    public Manager() {
        mediaCollection = new ArrayList<>();
    }

    // Method to load data from a CSV file
    public void loadData(String filename) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                if(line.trim().isEmpty()){
                    continue; // Skip empty lines
                }

                String[] parts = line.split(",");
                String type = parts[1];

                // Parse the line based on the media type and create the appropriate object
                if(type.equals("Movie")){
                    int ID = Integer.parseInt(parts[0]);
                    String title = parts[2];
                    String director = parts[3];
                    String country = parts[4];
                    int year = Integer.parseInt(parts[5]);
                    String rating = parts[6];
                    int duration = Integer.parseInt(parts[7]);
                    String description = parts[8];

                    mediaCollection.add(new Movie(ID, title, director, country, year, rating, duration, description));
                } 
                else if(type.equals("TV Show")){
                    int ID = Integer.parseInt(parts[0]);
                    String title = parts[2];
                    String director = parts[3];
                    String country = parts[4];
                    int year = Integer.parseInt(parts[5]);
                    String rating = parts[6];
                    int seasons = Integer.parseInt(parts[7].split(" ")[0]); // Assuming the format is "X seasons"
                    String description = parts[8];

                    mediaCollection.add(new TVShows(ID, title, director, country, year, rating, seasons, description));
                }
                else if (type.equals("Video Game")){
                    int ID = Integer.parseInt(parts[0]);
                    String title = parts[2];
                    String platform = parts[3];
                    int year = Integer.parseInt(parts[4]);
                    String genre = parts[5];
                    String publisher = parts[6];
                    double  copiesSold = Double.parseDouble(parts[7]);

                    mediaCollection.add(new VideoGames(ID, title, platform, year, genre, publisher, copiesSold));
                }
                else if (type.equals("Music Album")){
                    int ID = Integer.parseInt(parts[0]);
                    int year = Integer.parseInt(parts[2]);
                    String artist = parts[3];
                    String title = parts[4];
                    long globalSales = Long.parseLong(parts[5]);
                    int tracks = Integer.parseInt(parts[6]);
                    double duration = Double.parseDouble(parts[7]);
                    String genre = parts[8];

                    mediaCollection.add(new MusicAlbums(ID, year, artist, title, globalSales, tracks, duration, genre));
                }
            }
        }

    }

    // Methods to generate the inventory report
    public int countTotalMedia() {
        return mediaCollection.size();
    }

    // Methods to count each media type
    public int countMovies() {
        int count = 0;
        for (Media media : mediaCollection) {
            if (media instanceof Movie) {
                count++;
            }
        }
        return count;
    }

    // Similar methods for TV Shows, Video Games, and Music Albums
    public int countTVShows() {
        int count = 0;
        for (Media media : mediaCollection) {
            if (media instanceof TVShows) {
                count++;
            }
        }
        return count;
    }

    // Count video games
    public int countVideoGames() {
        int count = 0;
        for (Media media : mediaCollection) {
            if (media instanceof VideoGames) {
                count++;
            }
        }
        return count;
    }

    // Count music albums
    public int countMusicAlbums() {
        int count = 0;
        for (Media media : mediaCollection) {
            if (media instanceof MusicAlbums) {
                count++;
            }
        }
        return count;
    }

    // Method to find the oldest media item
    public ArrayList<Media> getMediaCollection() {
        return mediaCollection;
    }

    // Method to find the oldest media item
    public Media findOldestMedia() {
        if (mediaCollection.isEmpty()) {
            return null;
        }
        Media oldest = mediaCollection.get(0);
        for (Media media : mediaCollection) {
            if (media.getReleaseYear() < oldest.getReleaseYear()) {
                oldest = media;
            }
        }
        return oldest;
    }
    
    // Method to find the best-selling music album
    public MusicAlbums findBestSellingMusicAlbum() {
        MusicAlbums bestSelling = null;
        for (Media media : mediaCollection) {
            if (media instanceof MusicAlbums) {
                MusicAlbums album = (MusicAlbums) media;
                if (bestSelling == null || getMusicAlbumGlobalSales(album) > getMusicAlbumGlobalSales(bestSelling)) {
                    bestSelling = album;
                }
            }
        }
        return bestSelling;
    }

    // Helper method to get global sales for a music album using reflection
    private int getMusicAlbumGlobalSales(MusicAlbums album) {
        if (album == null) {
            return 0;
        }

        String[] methodNames = {"getGlobalSales", "getGlobalSale", "getSales"};
        for (String methodName : methodNames) {
            try {
                Object value = album.getClass().getMethod(methodName).invoke(album);
                if (value instanceof Number) {
                    return ((Number) value).intValue();
                }
            } catch (Exception ignored) {
            }
        }

        try {
            java.lang.reflect.Field field = album.getClass().getDeclaredField("globalSales");
            field.setAccessible(true);
            Object value = field.get(album);
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
        } catch (Exception ignored) {
        }

        return 0;
    }

    // Method to find the best-selling video game
    public VideoGames findBestSellingVideoGame() {
        VideoGames bestSelling = null;
        for (Media media : mediaCollection) {
            if (media instanceof VideoGames) {
                VideoGames game = (VideoGames) media;
                if (bestSelling == null || game.getCopiesSold() > bestSelling.getCopiesSold()) {
                    bestSelling = game;
                }
            }
        }
        return bestSelling;
    }

    // Method to find the most common age rating
    public String MostCommonAgeRating() {
        HashMap<String, Integer> ratingCount = new HashMap<>();

        for (Media media : mediaCollection) {
            String rating = null;

            if (media instanceof Movie) {
                rating = ((Movie) media).getRating();
            } else if (media instanceof TVShows) {
                rating = ((TVShows) media).getRating();
            }

            if (rating != null) {
                ratingCount.put(rating, ratingCount.getOrDefault(rating, 0) + 1);
            }
        }

        String mostCommonRating = null;
        int maxCount = 0;

        for (String rating : ratingCount.keySet()) {
            int count = ratingCount.get(rating);
            if (count > maxCount) {
                maxCount = count;
                mostCommonRating = rating;
            }
        }

        return mostCommonRating;
    }

    // Method to find the shortest movie
    public Movie FindShortestMovie() {
        Movie shortest = null;
        for (Media media : mediaCollection) {
            if (media instanceof Movie) {
                Movie movie = (Movie) media;
                if (shortest == null || movie.getDuration() < shortest.getDuration()) {
                    shortest = movie;
                }
            }
        }
        return shortest;
    }

    // Method to find the shortest music album
    public MusicAlbums FindShortestMusicAlbum() {
        MusicAlbums shortest = null;
        for (Media media : mediaCollection) {
            if (media instanceof MusicAlbums) {
                MusicAlbums album = (MusicAlbums) media;
                if (shortest == null || album.getDuration() < shortest.getDuration()) {
                    shortest = album;
                }
            }
        }
        return shortest;
    }
}