package CDSS.Main;// Importing necessary classes from the Model and CDSS.Page packages
import CDSS.Audit.AuditManager;
import CDSS.Core.Alert;
import CDSS.Core.ClinicalGuideline;
import CDSS.Core.Medication;
import CDSS.Page.*;
import CDSS.Patient.Patient;
import CDSS.Service.InitializeData;
import CDSS.User.Doctor;
import CDSS.User.HealthcareProfessional;
import CDSS.User.Nurse;
import CDSS.Utils.InputValidator;

import java.util.List;

/**
 * CDSS.main class for the Clinical Decision Support System (CDSS) Module.
 * This class handles the application flow based on the user's role (Nurse or Doctor).
 */
public class Main {
    // Static instances of pages to manage login, nurse, and doctor workflows
    static LoginPage loginPage = new LoginPage();
    static NursePage nursePage = new NursePage();
    static DoctorPage doctorPage = new DoctorPage();
    static AdminPage adminPage = new AdminPage();

    // Immutable lists initialized with data for patients, alerts, and clinical guidelines
    final private static List<Patient> patients = List.copyOf(InitializeData.generatePatients());
    final private static List<Alert> alertList = List.copyOf(InitializeData.generateAlert());
    final private static List<ClinicalGuideline> clinicalGuidelines = List.copyOf(InitializeData.generateClinicalGuideLine());

    /**
     * The main entry point of the CDSS Module.
     * Handles user login and directs them to their respective workflows based on their role.
     */
    public static void main(String[] args) {

        System.out.println("Hello and welcome to CDSS Module!");

        HealthcareProfessional user = null;  // Represents the logged-in user (either Nurse or Doctor)
        AuditManager manager = new AuditManager();  // Responsible for tracking user actions (audit trail)

        boolean running = true;  // Control variable to manage application loop

        while (running) {
            MenuOptions.showStartOption();
            int choice = InputValidator.getValidRangeIntInput("Please enter your choice: ", 2);
            switch (choice) {
                case 0:
                    // Case 0: Exit the application
                    running = false;  // Exit the loop to gracefully shut down the application
                    System.out.println("Exiting the CDSS Module. Goodbye!");
                    break;
                case 1:
                    // Case 1: Handle user login and workflow initiation
                    user = loginPage.login(user, manager);

                    // Assign patient data, alerts, and clinical guidelines to the logged-in user
                    user.setPatientList(patients);
                    user.setAlertList(alertList);
                    user.setClinicalGuidelines(clinicalGuidelines);

                    // Determine user role based on ID prefix and initiate appropriate workflow
                    if (user.getId().charAt(0) == 'N') {  // If ID starts with 'N', it's a Nurse
                        nursePage.startNurseFlow(user, manager);  // Start nurse-specific functionality
                    } else if (user.getId().charAt(0) == 'D') {  // If ID starts with 'D', it's a Doctor
                        doctorPage.startDoctorFlow(user, manager);  // Start doctor-specific functionality
                    }else if (user.getId().charAt(0) == 'A') {  // If ID starts with 'D', it's a Doctor
                        adminPage.startAdminFlow(user, manager);  // Start doctor-specific functionality
                    }

                    user = null; // Reset the user after logging out from DoctorPage
                    break;
                case 2:
                    // Case 2: Display entities like Patients, Doctors, Nurses, etc.
                    MenuOptions.showEntitiesOption();
                    int selectedPrint = InputValidator.getValidRangeIntInput("Please enter your choice: ", 5);
                    printAllEntities(selectedPrint);
                    break;
                default:
                    // Default case: Handle invalid menu choices
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Method to print different entities based on user selection.
     * @param choice integer representing the entity to be printed.
     */
    public static void printAllEntities(int choice) {
        switch (choice) {
            case 0:
                // Case 0: No action (exit display menu)
                break;
            case 1:
                // Case 1: Display all patient information
                System.out.println("======================= Displaying Patients =======================");
                for (Patient patient : patients) {
                    patient.displayPatientInfo();
                    System.out.println("------------------------------------------------------------------------------------------------");
                    System.out.println();
                }
                break;
            case 2:
                // Case 2: Display all doctor information
                System.out.println("======================= Displaying Doctors =======================");
                for (Doctor doctor : InitializeData.generateDoctor()) {
                    doctor.displayDoctorInfo();
                    System.out.println("------------------------------------------------------------------------------------------------");
                    System.out.println();
                }
                break;
            case 3:
                // Case 3: Display all nurse information
                System.out.println("======================= Displaying Nurses =======================");
                for (Nurse nurse : InitializeData.generateNurse()) {
                    nurse.displayNurseInfo();
                    System.out.println("------------------------------------------------------------------------------------------------");
                    System.out.println();
                }
                break;
            case 4:
                // Case 4: Display all medication information
                System.out.println("======================= Displaying Medications =======================");
                for (Medication medication : InitializeData.generateMedication()) {
                    medication.displayMedicationInfo();
                    System.out.println("------------------------------------------------------------------------------------------------");
                    System.out.println();
                }
                break;
            case 5:
                // Case 5: Display all clinical guideline information
                System.out.println("======================= Displaying Clinical Guidelines =======================");
                for (ClinicalGuideline clinicalGuideline : InitializeData.generateClinicalGuideLine()) {
                    clinicalGuideline.displayClinicalGuideline();
                    System.out.println("------------------------------------------------------------------------------------------------");
                    System.out.println();
                }
                break;
            default:
                // Default case: Handle unexpected input values for better error handling
                System.out.println("Invalid selection. Please choose a valid option.");
        }
    }
}
