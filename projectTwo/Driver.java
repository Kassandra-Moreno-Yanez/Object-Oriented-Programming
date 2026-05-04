import java.util.Scanner;

public class Driver {
    
    private static final String PATIENT_FILE = "patient.csv";
    private static final String MEDICAL_STAFF_FILE = "medicalstaff.csv";

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Login login = new Login(PATIENT_FILE, MEDICAL_STAFF_FILE);
        PatientManager patientManager = login.doLogin(scanner);

        // Main application loop
        boolean running = true;
        while (running) {
            printMenu(patientManager.getUser());
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    handleViewPatientInfo(patientManager, scanner);
                    break;
                case "2":
                    handleEditPatientInfo(patientManager, scanner);
                    break;
                case "3":
                    if (patientManager.getUser() instanceof MedicalStaff) {
                        patientManager.viewAllPatients();
                    } else {
                        System.out.println("Invalid option. Please try again.");
                    }
                    break;
                case "4":
                    patientManager.getReporter().runReporting(scanner);
                    break;
                case "5":
                    System.out.println("Logging out...");
                    scanner.close();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Prints the main menu options based on the user's role
    private static void printMenu(Users user) {
        System.out.println("== Main Menu ==");
        if (user instanceof Patient) {
            System.out.println("1. View My Information");
            System.out.println("2. Update My Information");
        } else if (user instanceof MedicalStaff) {
            System.out.println("1. View Patient Information");
            System.out.println("2. Update Patient Information");
            System.out.println("3. View All Patients");
            System.out.println("4. Reporting");
        }
        System.out.println("5. Logout");
        System.out.print("Select an option: ");
    }

    // Handles viewing patient information based on the user's role
    private static void handleViewPatientInfo(PatientManager patientManager, Scanner scanner) {
        if (patientManager.getUser() instanceof MedicalStaff) {
            System.out.print("Enter patient ID to view information: ");
            int id = Integer.parseInt(scanner.nextLine());
            try {
                patientManager.lookupPatient(id);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            patientManager.viewPatientInfo();
        }
    }

    // Handles editing patient information based on the user's role
    private static void handleEditPatientInfo(PatientManager patientManager, Scanner scanner) {
        if (patientManager.getUser() instanceof MedicalStaff) {
            System.out.print("Enter patient ID to edit information: ");
            int id = Integer.parseInt(scanner.nextLine());
            try {
                patientManager.lookupPatient(id);
                System.out.print("Enter field to edit (name, email, treatmentPlan): ");
                String field = scanner.nextLine();
                System.out.print("Enter new value: ");
                String newValue = scanner.nextLine();
                patientManager.editCurrentPatientInfo(field, newValue);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.print("Enter field to edit (name, email, treatmentPlan): ");
            String field = scanner.nextLine();
            System.out.print("Enter new value: ");
            String newValue = scanner.nextLine();
            patientManager.editCurrentPatientInfo(field, newValue);
        }
    }
}
