
public class MedicalStaff extends Users {
    private String password;
    private String name;
    private String email;
    private String departemnt;

    public MedicalStaff(int ID, String username, String password, String name, String email, String departemnt) {
        super(ID, username);
        this.password = password;
        this.name = name;
        this.email = email;
        this.departemnt = departemnt;
    }

    // Getters and setters
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartemnt() {
        return departemnt;
    }
    public void setDepartemnt(String departemnt) {
        this.departemnt = departemnt;
    }

    // Method to display medical staff information
    @Override
    public void printProfile() {
        System.out.println("=== Medical Staff Profile ===");
        System.out.println("ID:               " + getID());
        System.out.println("Username:         " + getUsername());
        System.out.println("Name:             " + name);
        System.out.println("Email:            " + email);
        System.out.println("Department:       " + departemnt);
    }
}
