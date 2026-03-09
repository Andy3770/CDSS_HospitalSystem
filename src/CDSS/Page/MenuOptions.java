package CDSS.Page;

/**
 * The MenuOptions class provides static methods to display various menu options
 * for healthcare professionals using the Clinical Decision Support System (CDSS).
 * It includes menus for the main dashboard, nurse-specific actions, and doctor-specific actions.
 */

public class MenuOptions {

    /**
     * Displays the main menu options for all healthcare professionals.
     * This menu is the primary navigation point after logging in.
     */

    public static void showMainMenuOption(){
        System.out.println("\n===== CDSS =====");
        System.out.println("1. View Patient Information");
        System.out.println("2. Feedback Mechanism");
        System.out.println("3. Log Out");
    }

    /**
     * Displays the options available for nurses when managing patient information.
     * These options are tailored to tasks typically handled by nursing staff.
     */

    public static void showNursePatientOption(){
        System.out.println("\n===== Nurse Options =====");
        System.out.println("1. Administer Medication");
        System.out.println("2. Check Medication Alert History");
        System.out.println("3. Enter Outcome Monitoring");
        System.out.println("4. Show Patient Information");
        System.out.println("0. Back");
    }

    /**
     * Displays the options available for doctors when managing patient information.
     * These options include diagnostic and treatment functionalities.
     */

    public static void showDoctorPatientOption(){
        System.out.println("\n===== Doctor Options =====");
        System.out.println("1. Update Patient Vital Signs");
        System.out.println("2. Update Patient Symptoms");
        System.out.println("3. Diagnose Patient");
        System.out.println("4. Prescribe Medications");
        System.out.println("0. Back");
    }

    public static void showAdminOption(){
        System.out.println("\n===== Admin Options =====");
        System.out.println("1. Walk-In");
        System.out.println("2. Walk-In Emergency");
        System.out.println("3. Dispatch Call");
        System.out.println("0. Back");
    }

    /**
     * Displays the options available for at the start of the program.
     * These options include logging into CDSS and printing all entities from each class.
     */

    public static void showStartOption(){
        System.out.println("\n===== Start Options =====");
        System.out.println("1. Login to CDSS");
        System.out.println("2. Print all entities");
        System.out.println("0. Quit");

    }
    /**
     * Displays the options available for printing of entities.
     * These options each display different classes initialized data. Mainly use for Software Engineer
     */

    public static void showEntitiesOption(){
        System.out.println("\n===== Start Options =====");
        System.out.println("1. Display all Patients (Include EHR)");
        System.out.println("2. Display all Doctors");
        System.out.println("3. Display all Nurses");
        System.out.println("4. Display all Medications");
        System.out.println("5. Display all Clinical Guidelines");
        System.out.println("0. Back");

    }

    public static void showDispatchManagementOptions(){
        System.out.println("\n=== Dispatch Call Management ===");
        System.out.println("1. Create New Dispatch");
        System.out.println("2. Update Dispatch Status");
        System.out.println("3. Update Screening by Doctor"); // can link to our doctor
        System.out.println("4. Update Patient Location");
        System.out.println("5. Add Emergency Procedures");
        System.out.println("6. View Dispatch Case");
        System.out.println("7. View Active Dispatches");
        System.out.println("0. Back to Admin Options");

    }

    public static void showEmergencyWalkInOptions() {
        System.out.println("\n=== Emergency Case Management ===");
        System.out.println("1. Register New Emergency Case");
        System.out.println("2. Update Emergency Case Status");
        System.out.println("3. Update Screening by Doctor");
        System.out.println("4. Add Emergency Procedures");
        System.out.println("5. Update Patient Location");
        System.out.println("6. View Active Emergency Cases");
        System.out.println("0. Back to Admin Options");
    }
}
