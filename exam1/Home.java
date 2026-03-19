package exam1;

public class Home {
    // All private attributes
    private int id;
    private String address;
    private int numberOfBathrooms;
    private int numberOfBedrooms;

    // Constructor to initialize the attributes
    public Home(int id, String address, int numberOfBathrooms, int numberOfBedrooms) {
        this.id = id;
        this.address = address;
        this.numberOfBathrooms = numberOfBathrooms;
        this.numberOfBedrooms = numberOfBedrooms;
    }

    // Getter and setter methods for each attribute
    public int getId() {
        return id;
    }   
    public void setId(int id) {
        this.id = id;
    }
    // Getter and setter for address, numberOfBathrooms, and numberOfBedrooms

    public static double averageBedrooms(ArrayList<Home> homes) {
        double total = 0;
        for (Home h : homes) {
            total += h.getNumberOfBedrooms();
        }
        return (int) (total / homes.size());
    }

    public static double totalProfit(ArrayList<Home> homes) {
        // Calculate total profit from both Houses and Apartments
        double totalRent = 0;
        double totalPrice = 0;
        
        // Loop through the list of homes and calculate profit based on type
        for (Home h : homes) {
            if (h instanceof House) {
                House house = (House) h;
                if (house.isSold()) {
                    totalPrice += house.getPrice();
                }
            } else if (h instanceof Apartment) {
                Apartment apt = (Apartment) h;
                if (apt.isOccupied()) {
                    totalRent += apt.getRent();
                }
            }
        }

        // Print the total profit for both types of homes
        System.out.println("Apartment Profit: $ " + totalRent);
        System.out.println("House Profit: $ " + totalPrice);

        // Return the total profit from both types of homes
        return totalRent + totalPrice;
    }
}
