package CDSS.User;

import CDSS.Core.Alert;
import CDSS.Audit.AuditManager;
import CDSS.Patient.ElectronicHealthRecord;
import CDSS.Patient.Patient;
import CDSS.Patient.Symptoms;

import java.util.Date;
import java.util.List;

/**
 * The {@code Nurse} class represents a healthcare professional responsible for patient care activities
 * such as administering medication, monitoring patient vitals, and managing patient alert histories
 * within the Clinical Decision Support System (CDSS).
 *
 * <p>The class extends {@link HealthcareProfessional}, inheriting common healthcare professional attributes
 * and methods while adding nurse-specific roles and permissions.</p>
 *
 * @see HealthcareProfessional
 * @see Patient
 * @see ElectronicHealthRecord
 * @see Alert
 * @see AuditManager
 */
public class Nurse extends HealthcareProfessional {

    private String role;
    private String assignedWard;
    private boolean canAdministerMedication;
    private String nursingLicenseNumber;
    private AuditManager manager = new AuditManager();

    /**
     * Constructs a {@code Nurse} object with specified attributes.
     *
     * @param name                   The nurse's name.
     * @param id                     The nurse's unique ID.
     * @param age                    The nurse's age.
     * @param department             The department the nurse belongs to.
     * @param password               The login password for the nurse.
     * @param role                   The specific role of the nurse (e.g., Head Nurse, Staff Nurse).
     * @param assignedWard           The ward assigned to the nurse.
     * @param canAdministerMedication Indicates whether the nurse is authorized to administer medication.
     * @param nursingLicenseNumber   The nurse's license number.
     */
    public Nurse(String name, String id, int age, String department, String password,
                 String role, String assignedWard, boolean canAdministerMedication, String nursingLicenseNumber) {
        super(name, id, age, department, password);
        this.role = role;
        this.assignedWard = assignedWard;
        this.canAdministerMedication = canAdministerMedication;
        this.nursingLicenseNumber = nursingLicenseNumber;
    }

    /**
     * GETTER & SETTER METHODS
     */

    /**
     * Retrieves the nurse's role.
     *
     * @return The role of the nurse.
     */
    public String getRole() { return role; }

    /**
     * Sets the nurse's role.
     *
     * @param role The role to assign to the nurse.
     */
    public void setRole(String role) { this.role = role; }

    /**
     * Retrieves the ward assigned to the nurse.
     *
     * @return The assigned ward.
     */
    public String getAssignedWard() { return assignedWard; }

    /**
     * Sets the ward assigned to the nurse.
     *
     * @param assignedWard The ward to assign to the nurse.
     */
    public void setAssignedWard(String assignedWard) { this.assignedWard = assignedWard; }

    /**
     * Checks if the nurse is authorized to administer medication.
     *
     * @return {@code true} if the nurse can administer medication; {@code false} otherwise.
     */
    public boolean canAdministerMedication() { return canAdministerMedication; }

    /**
     * Sets the nurse's permission to administer medication.
     *
     * @param canAdministerMedication {@code true} to grant permission; {@code false} to revoke.
     */
    public void setCanAdministerMedication(boolean canAdministerMedication) {
        this.canAdministerMedication = canAdministerMedication;
    }

    /**
     * Retrieves the nurse's license number.
     *
     * @return The nursing license number.
     */
    public String getNursingLicenseNumber() { return nursingLicenseNumber; }

    /**
     * Sets the nurse's license number.
     *
     * @param nursingLicenseNumber The license number to assign.
     */
    public void setNursingLicenseNumber(String nursingLicenseNumber) {
        this.nursingLicenseNumber = nursingLicenseNumber;
    }

    /**
     * PATIENT MANAGEMENT METHODS
     */

    /**
     * Assigns a list of patients to the nurse by filtering patients based on the nurse's ID.
     *
     * @param patients The list of patients to assign.
     */
    @Override
    public void setPatientList(List<Patient> patients) {
        super.setPatientList(patients, patient -> this.getId().equals(patient.getAssignedNurse()));
    }

    /**
     * Displays the medication alert history for a given patient.
     *
     * @param patient The patient whose alert history is being displayed.
     */
    @Override
    public void showMedicationAlertHistory(Patient patient) {
        System.out.println("Displaying medication alert history...");
        if (patient.getAlertHistory() != null) {
            patient.displayPatientAlerts();
        }
    }

    /**
     * Updates the patient's blood pressure in their Electronic Health Record (EHR).
     *
     * @param patient     The patient whose blood pressure is being updated.
     * @param systolicBP  The systolic blood pressure reading.
     * @param diastolicBP The diastolic blood pressure reading.
     */
    public void updatePatientBloodPressure(Patient patient, int systolicBP, int diastolicBP) {
        ElectronicHealthRecord patientElectronicHealthRecord = patient.getEHR();
        patientElectronicHealthRecord.updateBloodPressure(systolicBP, diastolicBP);
        System.out.println("Blood pressure updated successfully.");
    }

    /**
     * Throws an exception as nurses are not authorized to update patient symptoms.
     *
     * @param symptoms The symptoms to set.
     * @param patient  The patient whose symptoms are being updated.
     * @throws UnsupportedOperationException if the method is called.
     */
    @Override
    public void setPatientSymptoms(Symptoms symptoms, Patient patient) {
        throw new UnsupportedOperationException("Nurses cannot update patient symptoms.");
    }

    /**
     * Updates the patient's alert history with a new alert.
     *
     * @param patient The patient whose alert history is being updated.
     * @param alert   The alert to add to the patient's history.
     */
    public void setPatientAlertHistory(Patient patient, Alert alert) {
        patient.setAlertHistory(new Alert(alert.getGuidelineId(), alert.getAlertID(), alert.getAlertName(),
                alert.getSeverityLevel(), alert.getAlertType(), new Date(), alert.getOverrideReason()));
    }

    /**
     * Throws an exception as nurses are not authorized to update patient symptoms.
     *
     * @param patient The patient whose symptoms are being updated.
     * @throws UnsupportedOperationException if the method is called.
     */
    public void updatePatientSymptoms(Patient patient) {
        throw new UnsupportedOperationException("Nurses cannot update patient symptoms.");
    }

    /**
     * Updates the outcome monitoring data for a patient's medication in their EHR.
     *
     * @param patient        The patient whose outcome is being monitored.
     * @param medicationName The name of the medication being monitored.
     * @param outcome        The outcome to record.
     */
    public void updateOutcomeMonitoring(Patient patient, String medicationName, String outcome) {
        ElectronicHealthRecord patientElectronicHealthRecord = patient.getEHR();
        patientElectronicHealthRecord.addOutcomeMonitoringHistory(medicationName, outcome);
        System.out.println("Outcome monitoring updated successfully for " + medicationName);
    }

    /**
     * DISPLAY METHODS
     */

    /**
     * Displays detailed information about the nurse, including role, assigned ward,
     * and permissions for administering medication.
     */
    public void displayNurseInfo() {
        System.out.println("Nurse ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + getDepartment());
        System.out.println("Role: " + role);
        System.out.println("Assigned Ward: " + assignedWard);
        System.out.println("Can Administer Medication: " + (canAdministerMedication ? "Yes" : "No"));
        System.out.println("Nursing License Number: " + nursingLicenseNumber);
    }

}
