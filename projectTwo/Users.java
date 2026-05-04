public abstract class Users {
    private int ID;
    private String username;

    public Users(int ID, String username) {
        this.ID = ID;
        this.username = username;
    }

    // Getters
    public int getID() {
        return ID;
    }

    public String getUsername() {
        return username;
    }

    // Abstract method to be implemented by subclasses
    public abstract void printProfile();
}
