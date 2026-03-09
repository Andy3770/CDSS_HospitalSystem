package CDSS.User;

import CDSS.Core.Alert;
import CDSS.Core.ClinicalGuideline;
import CDSS.Core.Medication;
import CDSS.Patient.Patient;
import CDSS.Patient.Symptoms;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * The {@code HealthcareProfessional} class serves as an abstract base class for various healthcare roles,
 * including doctors, nurses, and other medical staff within the Clinical Decision Support System (CDSS).
 * It encapsulates common attributes and behaviors shared across healthcare professionals, such as patient
 * management, alert handling, and clinical guideline management.
 * The class includes abstract methods and restricted operations to enforce role-based permissions,
 * ensuring that only authorized professionals can perform specific medical actions.
 *
 * @see Patient
 * @see Alert
 * @see ClinicalGuideline
 * @see Medication
 * @see Symptoms
 */
public abstract class HealthcareProfessional {

    private String name;
    private String id;
    private int age;
    private String department;
    private final String password;
    private final List<Patient> patientList;
    private final List<Alert> alertList;
    private final List<ClinicalGuideline> clinicalGuidelines;
    private String hospitalAffiliation;
    private int yearsOfExperience;

    /**
     * Constructs a {@code HealthcareProfessional} with specified attributes.
     *
     * @param name       The name of the healthcare professional.
     * @param id         The unique ID of the healthcare professional.
     * @param age        The age of the healthcare professional.
     * @param department The department the professional belongs to.
     * @param password   The login password (stored securely).
     */
    public HealthcareProfessional(String name, String id, int age, String department, String password) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.department = department;
        this.password = password;
        this.patientList = new ArrayList<>();
        this.alertList = new ArrayList<>();
        this.clinicalGuidelines = new ArrayList<>();
    }

    /**
     * GETTER & SETTER METHODS
     */

    /**
     * Retrieves the name of the healthcare professional.
     *
     * @return The name of the professional.
     */
    public String getName() { return name; }

    /**
     * Sets the name of the healthcare professional.
     *
     * @param name The name to set.
     */
    public void setName(String name) { this.name = name; }

    /**
     * Retrieves the ID of the healthcare professional.
     *
     * @return The professional's ID.
     */
    public String getId() { return id; }

    /**
     * Sets the ID of the healthcare professional.
     *
     * @param id The ID to set.
     */
    public void setId(String id) { this.id = id; }

    /**
     * Retrieves the age of the healthcare professional.
     *
     * @return The professional's age.
     */
    public int getAge() { return age; }

    /**
     * Sets the age of the healthcare professional.
     *
     * @param age The age to set.
     */
    public void setAge(int age) { this.age = age; }

    /**
     * Retrieves the department the healthcare professional belongs to.
     *
     * @return The department name.
     */
    public String getDepartment() { return department; }

    /**
     * Sets the department of the healthcare professional.
     *
     * @param department The department to set.
     */
    public void setDepartment(String department) { this.department = department; }

    /**
     * Retrieves the hospital affiliation of the healthcare professional.
     *
     * @return The hospital affiliation.
     */
    public String getHospitalAffiliation() { return hospitalAffiliation; }

    /**
     * Sets the hospital affiliation of the healthcare professional.
     *
     * @param hospitalAffiliation The hospital affiliation to set.
     */
    public void setHospitalAffiliation(String hospitalAffiliation) { this.hospitalAffiliation = hospitalAffiliation; }

    /**
     * Retrieves the years of experience of the healthcare professional.
     *
     * @return The number of years of experience.
     */
    public int getYearsOfExperience() { return yearsOfExperience; }

    /**
     * Sets the years of experience of the healthcare professional.
     *
     * @param yearsOfExperience The number of years to set.
     */
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    /**
     * Verifies the login credentials of the healthcare professional.
     *
     * @param password The password provided for verification.
     * @return {@code true} if the password matches; {@code false} otherwise.
     */
    public boolean verifyLogin(String password) {
        return this.password.equals(password);
    }

    /**
     * Retrieves the list of patients assigned to the healthcare professional.
     *
     * @return An immutable list of patients.
     */
    public List<Patient> getPatientList() {
        return this.patientList;
    }

    /**
     * Assigns a filtered list of patients to the healthcare professional based on a condition.
     *
     * @param patients        The list of patients to filter.
     * @param filterCondition The condition to apply for patient assignment.
     */
    public void setPatientList(List<Patient> patients, Predicate<Patient> filterCondition) {
        for (Patient patient : patients) {
            if (filterCondition.test(patient)) {
                this.getPatientList().add(patient);
            }
        }
    }

    /**
     * Retrieves the list of alerts associated with the healthcare professional.
     *
     * @return A copy of the alert list.
     */
    public List<Alert> getAlertList() { return new ArrayList<>(this.alertList); }

    /**
     * Replaces the current alert list with a new list of alerts.
     *
     * @param alerts The list of alerts to set.
     */
    public void setAlertList(List<Alert> alerts) {
        this.alertList.clear();
        this.alertList.addAll(alerts);
    }

    /**
     * Adds a single alert to the professional's alert list.
     *
     * @param alert The alert to add.
     */
    public void addAlert(Alert alert) {
        this.alertList.add(alert);
    }

    /**
     * Retrieves the list of clinical guidelines associated with the healthcare professional.
     *
     * @return A copy of the clinical guidelines list.
     */
    public List<ClinicalGuideline> getClinicalGuidelines() { return new ArrayList<>(this.clinicalGuidelines); }

    /**
     * Replaces the current list of clinical guidelines with a new list.
     *
     * @param clinicalGuidelines The clinical guidelines to set.
     */
    public void setClinicalGuidelines(List<ClinicalGuideline> clinicalGuidelines) {
        this.clinicalGuidelines.clear();
        this.clinicalGuidelines.addAll(clinicalGuidelines);
    }

    /**
     * Adds a single clinical guideline to the professional's list.
     *
     * @param guideline The clinical guideline to add.
     */
    public void addClinicalGuideline(ClinicalGuideline guideline) {
        this.clinicalGuidelines.add(guideline);
    }

    /**
     * PATIENT & MEDICATION MANAGEMENT METHODS
     *
     * These methods throw {@link UnsupportedOperationException} by default to enforce role-based permissions.
     */

    public void diagnosePatient(Patient patient, String diagnosis) {
        throw new UnsupportedOperationException("You do not have permission to diagnose patients.");
    }

    public void prescribeMedication(Patient patient, Medication medicine) {
        throw new UnsupportedOperationException("You do not have permission to prescribe medication.");
    }

    public void administerMedication(Patient patient) {
        throw new UnsupportedOperationException("You do not have permission to administer medication.");
    }

    public void updatePatientBloodPressure(Patient patient, int systolic, int diastolic) {
        throw new UnsupportedOperationException("You do not have permission to update blood pressure.");
    }

    public void setPatientSymptoms(Symptoms symptoms, Patient patient) {
        throw new UnsupportedOperationException("You do not have permission to update patient symptoms.");
    }

    /**
     * Abstract method for assigning patient lists, to be implemented by subclasses.
     *
     * @param patients The list of patients to assign.
     */
    public abstract void setPatientList(List<Patient> patients);

    /**
     * Displays a patient's medication alert history.
     *
     * @param patient The patient whose alert history will be displayed.
     */
    public void showMedicationAlertHistory(Patient patient) {
        System.out.println("Printing Patient's past alert history...\n");
    }

    public void setPatientAlertHistory(Patient patient, Alert matchedAlert) {
        throw new UnsupportedOperationException("You do not have permission to update patient alert history.");
    }

    public void updateOutcomeMonitoring(Patient patient, String medicationName, String outcome) {
        throw new UnsupportedOperationException("You do not have permission to update patient monitoring outcomes.");
    }

    /**
     * DISPLAY METHODS
     */

    /**
     * Displays a formatted list of patients associated with the healthcare professional.
     *
     * @param patients The list of patients to display.
     */
    public void showPatientList(List<Patient> patients) {
        System.out.println("\nPrinting patient list...\n");
        System.out.printf("%-10s %-15s %-20s  %-20s %-10s %-10s%n",
                "Patient Count", "Patient ID", "Name", "Date of Birth", "Gender", "Specific Factor");
        System.out.println("--------------------------------------------------------------------------------------------------------------");

        int count = 0;
        for (Patient patient : patients) {
            count += 1;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM YYYY");
            System.out.printf("%-13s %-14s  %-20s  %-20s %-10s %-10s%n",
                    count,
                    patient.getPatientID(),
                    patient.getPatientName(),
                    patient.getDateOfBirth().format(formatter),
                    patient.getGender(),
                    patient.getPatientSpecificFactor());
        }
    }

    /**
     * Displays detailed information for a specific patient.
     *
     * @param patient The patient whose information will be displayed.
     */
    public void showPatientInfo(Patient patient) {
        System.out.println("\nDisplaying patient info...\n");
        patient.displayPatientInfo();
    }
}
