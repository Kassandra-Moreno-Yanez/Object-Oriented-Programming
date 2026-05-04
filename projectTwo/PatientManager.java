import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class PatientManager {
    private ArrayList<Patient> patients;

    private Users user;
    private Patient currentPatient;
    private String patientFile;

    public PatientManager(Users user, String patientFile, String medicalStaffFile) {
        this.user = user;
        this.patientFile = patientFile;
        this.patients = new ArrayList<>();
        loadPatients();
        sortPatients();

        // If the logged-in user is a patient, set the currentPatient to their profile
        if (user instanceof Patient) {
            currentPatient = findPatientByID(((Patient) user).getID());
        }
    }

    // Load patients from the file and populate the patients list
    private void loadPatients() {
        try (BufferedReader br = new BufferedReader(new FileReader(patientFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int ID = Integer.parseInt(parts[0]);
                    String username = parts[1];
                    String password = parts[2];
                    String name = parts[3];
                    String email = parts[4];
                    String treatmentPlan = parts[5];

                    patients.add(new Patient(ID, username, password, name, email, treatmentPlan));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading patient file: " + e.getMessage());
        }
    }

    // Sort patients by ID using bubble sort
    private void sortPatients() {
        for (int i = 0; i < patients.size() - 1; i++) {
            for (int j = 0; j < patients.size() - i - 1; j++) {
                if (patients.get(j).getID() > patients.get(j + 1).getID()) {
                    Patient temp = patients.get(j);
                    patients.set(j, patients.get(j + 1));
                    patients.set(j + 1, temp);
                }
            }
        }
    }

    // Additional sorting methods for reporting
    private ArrayList<Patient> sortPatientsByName() {
        ArrayList<Patient> sortedPatients = new ArrayList<>(patients);
        for (int i = 0; i < sortedPatients.size() - 1; i++) {
            for (int j = 0; j < sortedPatients.size() - i - 1; j++) {
                if (sortedPatients.get(j).getName().compareToIgnoreCase(sortedPatients.get(j + 1).getName()) > 0) {
                    Patient temp = sortedPatients.get(j);
                    sortedPatients.set(j, sortedPatients.get(j + 1));
                    sortedPatients.set(j + 1, temp);
                }
            }
        }
        return sortedPatients;
    }

    // Additional sorting method for email
    private ArrayList<Patient> sortPatientsByEmail() {
        ArrayList<Patient> sortedPatients = new ArrayList<>(patients);
        for (int i = 0; i < sortedPatients.size() - 1; i++) {
            for (int j = 0; j < sortedPatients.size() - i - 1; j++) {
                if (sortedPatients.get(j).getEmail().compareToIgnoreCase(sortedPatients.get(j + 1).getEmail()) > 0) {
                    Patient temp = sortedPatients.get(j);
                    sortedPatients.set(j, sortedPatients.get(j + 1));
                    sortedPatients.set(j + 1, temp);
                }
            }
        }
        return sortedPatients;
    }

    // Binary search to find a patient by ID
    private Patient findPatientByID(int ID) {
        int low = 0;
        int high = patients.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (patients.get(mid).getID() == ID) {
                return patients.get(mid);
            } else if (patients.get(mid).getID() < ID) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }

    // Method to view patient information
    public void viewPatientInfo() {
        currentPatient.printProfile();
    }

    // Method to view all patients (for medical staff)
    public void viewAllPatients() {
        if (user instanceof MedicalStaff) {
            System.out.println("== All Patients ==");
            for (Patient patient : patients) {
                patient.printProfile();
                System.out.println("--------------------");
            }
        } else {
            System.out.println("Access denied. Only medical staff can view all patients.");
        }
    }

    // Method to lookup patient information (for medical staff)
    public void lookupPatient(int id) throws Exception {
        if (user instanceof MedicalStaff) {
            Patient patient = findPatientByID(id);
            if (patient != null) {
                currentPatient = patient;
                patient.printProfile();
            } else {
                System.out.println("Patient with ID " + id + " not found.");
            }
        } else {
            throw new Exception("Access denied. Only medical staff can lookup patients.");
        }
    }

    // Method to get the current patient 
    public Patient getCurrentPatient() {
        return currentPatient;
    }

    // Method to get the logged-in user 
    public Users getUser() {
        return user;
    }

    // Method to edit patient information
    public void editCurrentPatientInfo(String field, String newValue) {
        if (currentPatient == null) {
            System.out.println("No patient is currently logged in.");
            return;
        }

        switch (field) {
            case "name":
                currentPatient.setName(newValue);
                break;
            case "email":
                currentPatient.setEmail(newValue);
                break;
            case "treatmentPlan":
                currentPatient.setTreatmentPlan(newValue);
                break;
            default:
                System.out.println("Invalid field.");
        }
        savePatients();
        System.out.println("Patient information updated successfully.");
    }

    // Method to save patients back to the file after editing
    private void savePatients() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(patientFile))) {
            for (Patient patient : patients) {
                pw.println(patient.getID() + "," + patient.getUsername() + "," + patient.getPassword() + "," +
                        patient.getName() + "," + patient.getEmail() + "," + patient.getTreatmentPlan());
            }
        } catch (IOException e) {
            System.out.println("Error writing to patient file: " + e.getMessage());
        }
    }

    // Method to get the reporting object
    public Reporting getReporter() {
    return new Reporting(patients, user, sortPatientsByName(), sortPatientsByEmail());
    }
}