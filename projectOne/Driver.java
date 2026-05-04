
public class Driver{
    public static void main(String[] args) throws Exception {
        // Check if a file name is provided as a command-line argument
        String filename;
        if (args.length > 0) {
            filename = args[0];
            System.out.println("Loading data from file: " + filename);
        } else {
            filename = "project1dataset.csv"; // Default file name
            System.out.println("No file name provided. Using default: " + filename);
        }

        // Create a Manager instance and load data from the specified file
        Manager manager = new Manager();
        manager.loadData(filename);

        for (Media media : manager.getMediaCollection()) {
            System.out.println(media);
        }

        // Generate and print the inventory report
        System.out.println("===== Media Mania Inventory Report =====");
        System.out.println();
        System.out.println("Total Media: " + manager.countTotalMedia());
        System.out.println("Total Movies: " + manager.countMovies());
        System.out.println("Total TV Shows: " + manager.countTVShows());
        System.out.println("Total Video Games: " + manager.countVideoGames());
        System.out.println("Total Music Albums: " + manager.countMusicAlbums());

        // Find and print the oldest media item
        Media oldest = manager.findOldestMedia();
        System.out.println("Oldest product (" + oldest.getReleaseYear() + "): " + oldest.getType());
        System.out.println();

        // Find and print the best-selling items in each category
        MusicAlbums bestSellingAlbum = manager.findBestSellingMusicAlbum();
        System.out.println("Most popular Music Album: " + bestSellingAlbum.getTitle() + " by " + bestSellingAlbum.getArtist() + " (" + bestSellingAlbum.getGlobalSells() + " sales)");
        System.out.println();

        // Find and print the best-selling video game
        VideoGames bestSellingGame = manager.findBestSellingVideoGame();
        System.out.println("Most popular Video Game: " + bestSellingGame.getTitle() + " (" + bestSellingGame.getCopiesSold() + " copies sold)");
        System.out.println();

        // Find and print the most common age rating
        String mostCommonRating = manager.MostCommonAgeRating();
        System.out.println("Most common rating: " + mostCommonRating);
        System.out.println();

        // Find and print the shortest movie and music album
        Movie ShortestMovie = manager.FindShortestMovie();
        System.out.println("Shortest Movie: " + ShortestMovie.getTitle() + " (" + ShortestMovie.getDuration() + " minutes)");
        System.out.println();

        // Find and print the shortest music album
        MusicAlbums ShortestAlbum = manager.FindShortestMusicAlbum();
        System.out.println("Shortest Music Album: " + ShortestAlbum.getTitle() + " (" + ShortestAlbum.getDuration() + " minutes)");
        System.out.println();

        System.out.println("===== End of Report =====");

    }
}