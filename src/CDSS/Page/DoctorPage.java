package CDSS.Page;

import CDSS.Audit.AuditManager;
import CDSS.Core.ClinicalGuideline;
import CDSS.Core.Medication;
import CDSS.Patient.Patient;
import CDSS.Patient.Symptoms;
import CDSS.Patient.VitalSigns;
import CDSS.Service.InitializeData;
import CDSS.User.HealthcareProfessional;
import CDSS.Utils.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * The {@code DoctorPage} class manages the user interface and workflow for doctors within the
 * Clinical Decision Support System (CDSS). It provides options for viewing and managing patient records,
 * accessing clinical guidelines, diagnosing patients, prescribing medications, and logging actions via an
 * {@link AuditManager}.
 *
 * <p>This class serves as a controller for doctor-specific functionalities, ensuring that
 * all patient-related activities are logged and validated.</p>
 *
 * @see HealthcareProfessional
 * @see AuditManager
 * @see Patient
 * @see Medication
 * @see ClinicalGuideline
 */

public class DoctorPage {

    /**
     * Starts the doctor workflow, providing options for viewing and managing patients,
     * accessing clinical guidelines, and logging out.
     *
     * @param doctor       The logged-in healthcare professional (doctor).
     * @param auditManager The audit manager responsible for logging actions.
     */
    public void startDoctorFlow(HealthcareProfessional doctor, AuditManager auditManager) {
        while (true) {
            MenuOptions.showMainMenuOption();  // Display main menu options for the doctor
            int choice = InputValidator.getValidIntInput("Enter your choice: ");  // Validate integer input

            switch (choice) {
                case 1:  // View and manage patient list
                    while (true) {
                        List<Patient> patientsList = doctor.getPatientList();  // Retrieve the doctor's assigned patients
                        doctor.showPatientList(patientsList);  // Display the list of patients
                        auditManager.logAction(doctor.getId(), "VIEW PATIENT LIST", "Patient List", "SUCCESS");  // Log action

                        int patientDetailChoice = InputValidator.getValidIntInput(
                                "\nEnter patient number to view details (or enter 0 to go back): ");

                        if (patientDetailChoice == 0) {
                            break;  // Return to main menu
                        }

                        if (patientDetailChoice < 1 || patientDetailChoice > patientsList.size()) {
                            System.out.println("Invalid patient number! Please try again.");
                            continue;  // Prompt user to retry if invalid input
                        }

                        while (true) {
                            Patient selectedPatient = patientsList.get(patientDetailChoice - 1);  // Select the patient
                            doctor.showPatientInfo(selectedPatient);  // Display patient details
                            auditManager.logAction(doctor.getId(), "VIEW PATIENT RECORD",
                                    "Patient: " + selectedPatient.getPatientID(), "SUCCESS");

                            MenuOptions.showDoctorPatientOption();  // Display patient-specific options
                            int doctorInput = InputValidator.getValidIntInput("Enter your choice: ");

                            switch (doctorInput) {
                                case 0:
                                    break;  // Go back to patient list
                                case 1:
                                    updatePatientVitalSigns(selectedPatient, doctor, auditManager);  // Update vital signs
                                    continue;
                                case 2:
                                    updatePatientSymptoms(selectedPatient, doctor, auditManager);  // Update symptoms
                                    continue;
                                case 3:
                                    diagnosePatient(selectedPatient, doctor, auditManager);  // Diagnose patient
                                    continue;
                                case 4:
                                    prescribeMedications(selectedPatient, doctor, auditManager);  // Prescribe medications
                                    continue;
                                default:
                                    System.out.println("Invalid choice! Please try again.");
                                    continue;  // Prompt user to retry if invalid option
                            }
                            break;  // Exit patient menu and return to patient list
                        }
                    }
                    continue;  // Return to main menu after managing patients
                case 2:  // Access clinical guidelines
                    List<ClinicalGuideline> clinicalGuidelines = doctor.getClinicalGuidelines();  // Retrieve guidelines
                    FeedbackPage.createFeedbackMechanism(clinicalGuidelines);  // Provide feedback mechanism for guidelines
                    continue;  // Return to main menu
                case 3:  // Log out
                    auditManager.logAction(doctor.getId(), "END SESSION", "DOCTOR PORTAL", "SUCCESS");
                    return;  // Exit the session
                default:
                    System.out.println("Invalid choice! Please try again.");
                    continue;  // Prompt retry for invalid main menu option
            }
        }
    }

    /**
     * Updates the vital signs of the selected patient.
     *
     * @param patient      The patient whose vital signs are being updated.
     * @param doctor       The doctor performing the update.
     * @param auditManager The audit manager for logging actions.
     */
    public static void updatePatientVitalSigns(Patient patient, HealthcareProfessional doctor, AuditManager auditManager) {
        System.out.println("========== Update Patient Vital Signs ==========");
        System.out.println("Printing " + patient.getPatientName() + "'s current vital signs...");
        System.out.println(patient.getEHR().getVitalSigns().toString());  // Display current vital signs
        auditManager.logAction(doctor.getId(), "UPDATE PATIENT RECORD", "Patient: " + patient.getPatientID(), "SUCCESS");

        // Prompt for new vital sign values
        double temperature = InputValidator.getValidDoubleInput("Please enter the temperature: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ temperature, "Patient: " + patient.getPatientID() + "'s temperature", "SUCCESS");
        int hr = InputValidator.getValidIntInput("Please enter the heart rate: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ hr, "Patient: " + patient.getPatientID() + "'s heart rate", "SUCCESS");
        int sysBloodPressure = InputValidator.getValidIntInput("Please enter the systolic blood pressure: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ sysBloodPressure, "Patient: " + patient.getPatientID() + "'s systolic blood pressure", "SUCCESS");
        int diaBloodPressure = InputValidator.getValidIntInput("Please enter the diastolic blood pressure: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ diaBloodPressure, "Patient: " + patient.getPatientID() + "'s diastolic blood pressure", "SUCCESS");
        int respiratory = InputValidator.getValidIntInput("Please enter the respiratory rate: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ respiratory, "Patient: " + patient.getPatientID() + "'s respiratory rate", "SUCCESS");

        // Update patient's vital signs
        patient.getEHR().setVitalSigns(new VitalSigns(temperature, hr, sysBloodPressure, diaBloodPressure, respiratory));

        System.out.println(patient.getPatientName() + "'s vital signs have been updated.");

    }

    /**
     * Updates the symptoms of the selected patient.
     *
     * @param patient      The patient whose symptoms are being updated.
     * @param doctor       The doctor performing the update.
     * @param auditManager The audit manager for logging actions.
     */
    public static void updatePatientSymptoms(Patient patient, HealthcareProfessional doctor, AuditManager auditManager) {
        String symptomName = InputValidator.getValidStringInput("Enter patient's symptoms: ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ symptomName, "Patient: " + patient.getPatientID() + "'s symptoms", "SUCCESS");
        int severity = InputValidator.getValidRangeIntInput("Enter symptom's severity (0-10): ",10);
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ severity, "symptom's severity", "SUCCESS");
        int duration = InputValidator.getValidRangeIntInput("Enter duration of symptoms (days): ",50);
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ duration, "duration of symptoms", "SUCCESS");
        String clinicianNotes = InputValidator.getValidStringWithSpaceInput("Doctor's notes:  ");
        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ clinicianNotes, "doctor notes", "SUCCESS");

        Symptoms newSymptom = new Symptoms(symptomName,severity,duration,clinicianNotes);

        doctor.setPatientSymptoms(newSymptom, patient);  // Update patient's symptoms
        auditManager.logAction(doctor.getId(), "UPDATE SYMPTOMS", "Patient: " + patient.getPatientID(), "SUCCESS");
    }

    /**
     * Diagnoses the selected patient, allowing the doctor to accept or override CDSS diagnosis.
     *
     * @param selectedPatient The patient being diagnosed.
     * @param doctor          The doctor making the diagnosis.
     * @param auditManager    The audit manager for logging actions.
     */
    public static void diagnosePatient(Patient selectedPatient, HealthcareProfessional doctor, AuditManager auditManager) {
        List<String> cdssDiagnosis = cdssAnalyzeSymptoms(selectedPatient.getEHR().getSymptoms().getLast(), doctor);
        System.out.println("CDSS Suggests: ");
        String outcome = "SUCCESS";
        for (int i = 0; i < cdssDiagnosis.size(); i++) {
            System.out.println((i+1) + ". " + cdssDiagnosis.get(i));
            if (i == cdssDiagnosis.size()-1){
                while (true){
                    String doctorConfirmation = InputValidator.getValidStringInput("Doctor " + doctor.getName() +
                            ", do you agree with the CDSS diagnosis? (yes/no): ");

                    auditManager.logAction(doctor.getId(), "USER ENTERED: "+ doctorConfirmation, "CDSS diagnosis", "SUCCESS");
                    if (doctorConfirmation.equalsIgnoreCase("no")) {
                        System.out.println("===== Override CDSS Diagnosis =====");
                        String diagnosis = InputValidator.getValidStringWithSpaceInput("Enter your diagnosis: ");
                        doctor.diagnosePatient(selectedPatient, diagnosis);  // Override diagnosis
                        outcome = "OVERRIDDEN";
                        auditManager.logAction(doctor.getId(), "DIAGNOSE PATIENT", "Patient: " + selectedPatient.getPatientID(), outcome);
                        auditManager.logAction(doctor.getId(), "USER ENTERED: "+ diagnosis, "Patient: " + selectedPatient.getPatientID() + "'s override diagnosis", "SUCCESS");
                        break;
                    } else if (doctorConfirmation.equalsIgnoreCase("yes")) {
                        int choice = InputValidator.getValidRangeIntInput("Enter choice of Diagnosis: ", cdssDiagnosis.size());
                        doctor.diagnosePatient(selectedPatient, cdssDiagnosis.get(choice-1));  // Accept CDSS diagnosis
                        auditManager.logAction(doctor.getId(), "DIAGNOSE PATIENT", "Patient: " + selectedPatient.getPatientID(), outcome);

                        break;
                    }else{
                        System.out.println("Invalid Input!\n");
                    }
                }
            }
        }
    }

    /**
     * Prescribes medication to the selected patient.
     *
     * @param patient      The patient receiving the medication.
     * @param doctor       The doctor prescribing the medication.
     * @param auditManager The audit manager for logging actions.
     */
    public static void prescribeMedications(Patient patient, HealthcareProfessional doctor, AuditManager auditManager) {
        List<Medication> medications = InitializeData.generateMedication();  // Retrieve available medications

        // Display medication options
        for (int i = 0; i < medications.size(); i++) {
            System.out.println((i + 1) + ". " + medications.get(i).getMedicationName());
        }
        int choice = InputValidator.getValidRangeIntInput("Select a medication by number: ", medications.size());
        Medication medicationSelected = medications.get(choice - 1);  // Select medication

        doctor.prescribeMedication(patient, medicationSelected);  // Prescribe the medication

        System.out.println("================================");
        System.out.println("Medication " + medicationSelected.getMedicationName() + " prescribed to " + patient.getPatientName());
        System.out.println("================================");

        auditManager.logAction(doctor.getId(), "PRESCRIBE MEDICATION",
                "Patient: " + patient.getPatientID() + ", Medication: " + medicationSelected.getMedicationName(), "SUCCESS");
    }
    /**
     * Analyzes the provided symptom using the Clinical Decision Support System (CDSS)
     * guidelines associated with the healthcare professional. It returns a list of
     * possible diagnoses based on matching clinical guidelines.
     *
     * <p>The method checks if the symptom matches any clinical guideline categorized
     * under "Symptom" and includes supporting evidence that corresponds to the provided
     * symptom's name. If no matches are found, it returns a default message indicating
     * that further tests are required.</p>
     *
     * @param symptom The {@link Symptoms} object representing the patient's symptom to be analyzed.
     * @param doctor  The {@link HealthcareProfessional} whose clinical guidelines will be used for analysis.
     * @return A {@link List} of possible diagnoses. If no matches are found, the list will contain
     *         a default message: "Diagnosis Unclear - Further Tests Required".
     *
     * @see ClinicalGuideline
     * @see Symptoms
     * @see HealthcareProfessional
     */
    // Method to Analyze Symptoms and Return Diagnosis
    public static List<String> cdssAnalyzeSymptoms(Symptoms symptom, HealthcareProfessional doctor) {
        List<String> CDSSDiagnosis = new ArrayList<>();

        for (ClinicalGuideline guidelineSymptom : doctor.getClinicalGuidelines()) {
            if (guidelineSymptom.getGuideLineType().equals("Symptom") &&
                    guidelineSymptom.getSupportingEvidence().contains(symptom.getSymptomName())) {
                CDSSDiagnosis.add(guidelineSymptom.getGuideDescription());
            }
        }

        if (CDSSDiagnosis.isEmpty()) {
            CDSSDiagnosis.add("Diagnosis Unclear - Further Tests Required");
        }

        // Return possible Diagnosis
        return CDSSDiagnosis;
    }
}
