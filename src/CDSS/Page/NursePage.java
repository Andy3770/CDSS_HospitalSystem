package CDSS.Page;

import CDSS.Audit.AuditManager;
import CDSS.Core.Alert;
import CDSS.Core.ClinicalGuideline;
import CDSS.Core.Medication;
import CDSS.Patient.Patient;
import CDSS.User.HealthcareProfessional;
import CDSS.Utils.InputValidator;

import java.util.List;

/**
 * The NursePage class manages the workflow for nurses in the Clinical Decision Support System (CDSS).
 * It allows nurses to view patient information, administer medications, enter outcome monitoring,
 * and handle medication alerts according to clinical guidelines.
 */
public class NursePage {

    /**
     * Starts the nurse workflow, providing options for viewing patients,
     * administering medication, and entering feedback.
     *
     * @param nurse         The logged-in healthcare professional (nurse).
     * @param auditManager  The audit manager responsible for logging nurse actions.
     */
    public void startNurseFlow(HealthcareProfessional nurse, AuditManager auditManager) {
        List<Alert> alerts = nurse.getAlertList();  // Retrieve list of alerts associated with the nurse
        List<ClinicalGuideline> clinicalGuidelines = nurse.getClinicalGuidelines();  // Retrieve clinical guidelines

        while (true) {
            MenuOptions.showMainMenuOption();  // Display the main menu options
            int choice = InputValidator.getValidIntInput("Enter your choice: ");  // Validate input from the nurse
            if (choice == 1) {
                selectAndProcessPatient(nurse, alerts, clinicalGuidelines, auditManager);  // Patient management
            } else if (choice == 2) {
                FeedbackPage.createFeedbackMechanism(clinicalGuidelines);  // Provide feedback on clinical guidelines
            } else if (choice == 3) {
                auditManager.logAction(nurse.getId(), "END SESSION", "NURSE PORTAL", "SUCCESS");  // Log session end
                break;  // Exit the workflow
            }
        }
    }

    /**
     * Displays the patient list and allows the nurse to view details and perform actions on selected patients.
     *
     * @param nurse              The nurse accessing patient information.
     * @param alerts             List of alerts relevant to patient medications.
     * @param clinicalGuidelines List of clinical guidelines for reference.
     * @param auditManager       The audit manager for logging nurse actions.
     */
    public static void selectAndProcessPatient(HealthcareProfessional nurse, List<Alert> alerts,
                                               List<ClinicalGuideline> clinicalGuidelines, AuditManager auditManager) {
        while (true) {
            List<Patient> patientsList = nurse.getPatientList();  // Retrieve list of patients
            nurse.showPatientList(patientsList);  // Display patients to the nurse
            auditManager.logAction(nurse.getId(), "VIEW PATIENT LIST", "Patient List", "SUCCESS");

            int patientDetailChoice = InputValidator.getValidRangeIntInput(
                    "Enter patient number to view details (or enter 0 to go back): ", patientsList.size());

            if (patientDetailChoice == 0) {
                break;  // Return to the main menu
            }

            Patient selectedPatient = patientsList.get(patientDetailChoice - 1);  // Select the patient
            nurse.showPatientInfo(selectedPatient);  // Display selected patient's information
            auditManager.logAction(nurse.getId(), "VIEW PATIENT RECORD", "PATIENT " + selectedPatient.getPatientID(), "SUCCESS");

            // Provide options for actions on the selected patient
            while (true) {
                MenuOptions.showNursePatientOption();  // Display nurse-specific options
                int nurseInput = InputValidator.getValidIntInput("Enter your choice: ");

                switch (nurseInput) {
                    case 1:
                        showPatientMedicationHistory(nurse, selectedPatient, clinicalGuidelines, alerts, auditManager);
                        break;
                    case 2:
                        nurse.showMedicationAlertHistory(selectedPatient);
                        break;
                    case 3:
                        enterOutcomeMonitoring(nurse, selectedPatient, auditManager);
                        break;
                    case 4:
                        nurse.showPatientInfo(selectedPatient);  // Re-display patient info
                        break;
                    case 0:
                        return;  // Go back to the patient list
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }

    /**
     * Allows the nurse to enter outcome monitoring for a specific medication.
     *
     * @param nurse        The nurse entering the monitoring data.
     * @param patient      The patient whose outcome is being monitored.
     * @param auditManager The audit manager for logging the action.
     */
    public static void enterOutcomeMonitoring(HealthcareProfessional nurse, Patient patient, AuditManager auditManager) {
        System.out.println("\nEnter outcome monitoring for patient: " + patient.getPatientName());

        List<Medication> medicationList = patient.getMedications();  // Get the list of prescribed medications
        if (medicationList.isEmpty()) {
            System.out.println("No medications found for this patient.");
            return;
        }

        for (int i = 0; i < medicationList.size(); i++) {
            System.out.println((i + 1) + ". " + medicationList.get(i).getMedicationName());  // Display medications
        }

        int medicationChoice = InputValidator.getValidRangeIntInput(
                "Enter the medication number for which you want to enter outcome monitoring: ", medicationList.size());
        Medication selectedMedication = medicationList.get(medicationChoice - 1);  // Select medication

        String outcomeResponse = InputValidator.getValidStringWithSpaceInput(
                "Enter patient's response after medication (e.g., Improved, Unchanged, Side Effects): ");
        nurse.updateOutcomeMonitoring(patient, selectedMedication.getMedicationName(), outcomeResponse);  // Update outcome

        auditManager.logAction(nurse.getId(), "ENTER OUTCOME MONITORING", "Patient: " + patient.getPatientID() + "'s outcome monitoring", "SUCCESS");
        auditManager.logAction(nurse.getId(), "USER ENTERED:" + outcomeResponse, "Patient: " + patient.getPatientID() + "'s outcome monitoring", "SUCCESS");
    }

    /**
     * Displays the patient's medication history and handles medication administration based on alerts and guidelines.
     *
     * @param nurse              The nurse administering medication.
     * @param patient            The patient whose medication history is being viewed.
     * @param clinicalGuidelines List of clinical guidelines to reference.
     * @param alerts             List of medication-related alerts.
     * @param auditManager       The audit manager for logging actions.
     */
    public static void showPatientMedicationHistory(HealthcareProfessional nurse, Patient patient,
                                                    List<ClinicalGuideline> clinicalGuidelines, List<Alert> alerts,
                                                    AuditManager auditManager) {
        List<Medication> medicationHistory = patient.getMedications();  // Get medication history
        auditManager.logAction(nurse.getId(), "VIEW MEDICATION HISTORY", "Patient: " + patient.getPatientID(), "SUCCESS");

        for (Medication med : medicationHistory) {
            med.displayPatientMedication();  // Display each medication

            ClinicalGuideline matchedGuideline = findGuidelineById(clinicalGuidelines, med.getGuidelineId());
            if (matchedGuideline != null) {
                matchedGuideline.displayGuidelineForPatient();  // Display associated guideline if available
            } else {
                System.out.println("No clinical guideline found for this medication.");
            }

            // Check for medication alerts
            Alert matchedAlert = SharedMethod.findAlertByID(alerts, med.getGuidelineId());
            if (matchedAlert != null && matchedGuideline != null) {
                administerMedication(nurse, matchedAlert, matchedGuideline, patient, auditManager);  // Administer medication
                nurse.setPatientAlertHistory(patient, matchedAlert);  // Log the alert history
            }

            askNurseMedicationConfirmation();  // Confirm medication administration
        }
    }

    /**
     * Administers medication to a patient, handling alerts and override conditions.
     *
     * @param nurse             The nurse administering the medication.
     * @param alert             The alert associated with the medication.
     * @param clinicalGuideline The clinical guideline for administering the medication.
     * @param patient           The patient receiving the medication.
     * @param auditManager      The audit manager for logging the action.
     */
    public static void administerMedication(HealthcareProfessional nurse, Alert alert,
                                            ClinicalGuideline clinicalGuideline, Patient patient,
                                            AuditManager auditManager) {
        alert.displayAlertForPatient();  // Display any alerts before administration
        String outcomeResponse;
        auditManager.logAction(nurse.getId(), "ADMINISTER MEDICATION", "Patient: " + patient.getPatientID(), "OVERRIDDEN");
        while (true) {
            int systolicBP = InputValidator.getValidIntInput("Please enter Systolic BP: ");
            if (systolicBP <= clinicalGuideline.getBloodPressureSystolicThreshHold()) {
                // Prompt for override if systolic BP is too low
                if (InputValidator.getValidStringInput("Systolic BP is too low, would you like to override? (Yes/No): ")
                        .equalsIgnoreCase("Yes")) {
                    systolicBP = InputValidator.getValidIntInput("Please enter Systolic BP again: ");
                    outcomeResponse = InputValidator.getValidStringWithSpaceInput("Please enter override reason: ");
                    alert.setOverrideReason(outcomeResponse);
                    auditManager.logAction(nurse.getId(), "USER ENTERED:" + outcomeResponse, "Override reason", "SUCCESS");
                } else {
                    return;  // Abort medication administration if override is not approved
                }
            }

            int diastolicBP = InputValidator.getValidIntInput("Please enter Diastolic BP before proceeding: ");
            nurse.updatePatientBloodPressure(patient, systolicBP, diastolicBP);  // Update patient's blood pressure


            return;  // Exit after successful medication administration
        }
    }

    /**
     * Asks the nurse to confirm if the medication has been administered.
     * Provides feedback based on the nurse's input.
     */
    public static void askNurseMedicationConfirmation() {
        while (true) {
            String response = InputValidator.getValidStringInput("\nHas this medication been administered? (yes/no): ");
            switch (response.toLowerCase()) {
                case "yes" -> {
                    System.out.println("✅ Medication has been administered.");
                    return;
                }
                case "no" -> {
                    System.out.println("❌ Medication not administered. Moving to the next one.");
                    return;
                }
                default -> System.out.println("❌ Invalid input! Please enter a valid option (yes/no).");
            }
        }
    }

    /**
     * Finds a clinical guideline based on the provided guideline ID.
     *
     * @param guidelines List of available clinical guidelines.
     * @param guidelineID The ID of the guideline to find.
     * @return The matched ClinicalGuideline object, or null if not found.
     */
    public static ClinicalGuideline findGuidelineById(List<ClinicalGuideline> guidelines, String guidelineID) {
        for (ClinicalGuideline guideline : guidelines) {
            if (guideline.getGuidelineId().equalsIgnoreCase(guidelineID)) {
                return guideline;  // Return the found guideline
            }
        }
        return null;  // Return null if no guideline matches
    }
}
