import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Login {
    
    private String patientFile;
    private String medicalStaffFile;

    public Login(String patientFile, String medicalStaffFile) {
        this.patientFile = patientFile;
        this.medicalStaffFile = medicalStaffFile;
    }

    // Handles the login process and returns a PatientManager instance for the logged-in user
    public PatientManager doLogin(Scanner scanner){
        while (true){
            System.out.println("=== Hospital Management System Login ===");
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            Users user = authenticate(username, password);

            if (user == null){
                user = authenticateMedicalStaff(username, password);
            }

            if (user != null) {
                System.out.println("Login successful! Welcome, " + user.getUsername() + "!");
                return new PatientManager(user, patientFile, medicalStaffFile);
            } else {
                System.out.println("Invalid username or password. Please try again.");
            }
        }
    }

    // Authenticate patient credentials against the patient file
    private Users authenticate(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(patientFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int ID = Integer.parseInt(parts[0]);
                    String fileUsername = parts[1];
                    String filePassword = parts[2];
                    String name = parts[3];
                    String email = parts[4];
                    String treatmentPlan = parts[5];

                    if (fileUsername.equals(username) && filePassword.equals(password)) {
                        return new Patient(ID, fileUsername, filePassword, name, email, treatmentPlan);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading patient file: " + e.getMessage());
        }
        return null;
    }

    // Authenticate medical staff credentials against the medical staff file
    private Users authenticateMedicalStaff(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(medicalStaffFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int ID = Integer.parseInt(parts[0]);
                    String fileUsername = parts[1];
                    String filePassword = parts[2];
                    String name = parts[3];
                    String email = parts[4];
                    String department = parts[5];

                    if (fileUsername.equals(username) && filePassword.equals(password)) {
                        return new MedicalStaff(ID, fileUsername, filePassword, name, email, department);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading medical staff file: " + e.getMessage());
        }
        return null;
    }
}
