
public class Patient extends Users {
    private String password;
    private String name;
    private String email;
    private String treatmentPlan;

    public Patient(int ID, String username, String password, String name, String email, String treatmentPlan) {
        super(ID, username);
        this.password = password;
        this.name = name;
        this.email = email;
        this.treatmentPlan = treatmentPlan;
    }

    // Getters and Setters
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
    public String getTreatmentPlan() {
        return treatmentPlan;
    }
    public void setTreatmentPlan(String treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
    }
    
    // Method to print patient profile
    @Override
    public void printProfile() {
        System.out.println("=== Patient Profile ===");
        System.out.println("ID:               " + getID());
        System.out.println("Username:         " + getUsername());
        System.out.println("Name:             " + name);
        System.out.println("Email:            " + email);
        System.out.println("Treatment Plan:   " + treatmentPlan);
    }


}
