public class Apartment extends Home {
    // private attributes specific to Apartment such as: unitNumber, rent, and occupied

    // Constructor to initialize all attributes, including those from Home
    public Apartment(int id, String address, int numberOfBathrooms, int numberOfBedrooms, int unitNumber, double rent, boolean occupied) {
        // Call the constructor of the superclass (Home)
        super(id, address, numberOfBathrooms, numberOfBedrooms);
        this.unitNumber = unitNumber;
        this.rent = rent;
        this.occupied = occupied;
    }

    // rest of class unchanged
}