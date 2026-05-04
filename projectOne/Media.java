public class Media {
    //private attributes all media have
    private int ID;
    private String type;
    private int releaseYear;
    
    //constructor to initialize all attributes
    public Media(int ID, String type, int releaseYear) {
        this.ID = ID;
        this.type = type;
        this.releaseYear = releaseYear;
    }

    //getter and setter methods for each attribute
    public int getID() {
        return ID;
    } 
    public void setID(int ID) {
        this.ID = ID;
    }  
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
}
