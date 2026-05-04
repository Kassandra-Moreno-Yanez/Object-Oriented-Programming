import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Reporting {
    private ArrayList<Patient> patientsByID;
    private ArrayList<Patient> patientsByName;
    private ArrayList<Patient> patientsByEmail;
    private Users currentUser;

    public Reporting(ArrayList<Patient> patientsByID, Users currentUser, ArrayList<Patient> patientsByName, ArrayList<Patient> patientsByEmail) {
        this.patientsByID = patientsByID;
        this.currentUser = currentUser;
        this.patientsByName = patientsByName;
        this.patientsByEmail = patientsByEmail;
    }

    public void runReporting(Scanner scanner) {
        System.out.println("== Reporting Menu ==");
        System.out.print("Enter file name to export report (or press Enter to skip): ");
        String fileName = scanner.nextLine();
        if (!fileName.isEmpty()) {
            exportReportToCSV(fileName);
        }

        while (true) {
            System.out.println("1. View Patients by ID");
            System.out.println("2. View Patients by Name");
            System.out.println("3. View Patients by Email");
            System.out.println("4. Export Report to CSV");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    displayPatients(patientsByID);
                    break;
                case "2":
                    displayPatients(patientsByName);
                    break;
                case "3":
                    displayPatients(patientsByEmail);
                    break;
                case "4":
                    exportReportToCSV();
                    break;
                case "5":
                    System.out.println("Exiting Reporting.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }


    private void displayPatients(ArrayList<Patient> patients) {
        System.out.println("ID\tName\tEmail\tTreatment Plan");
        for (Patient patient : patients) {
            System.out.println(patient.getID() + "\t" + patient.getName() + "\t" + patient.getEmail() + "\t" + patient.getTreatmentPlan());
        }
    }

    private void exportReportToCSV() {
        exportReportToCSV("patient_report.csv");
    }

    private void exportReportToCSV(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("ID,Name,Email,Treatment Plan");
            for (Patient patient : patientsByID) {
                pw.println(patient.getID() + "," + patient.getName() + "," + patient.getEmail() + "," + patient.getTreatmentPlan());
            }
            System.out.println("Report exported to " + fileName);
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}