package CDSS.User;

import CDSS.Core.Medication;
import CDSS.Patient.Patient;
import CDSS.Patient.Symptoms;

import java.util.List;

/**
 * The {@code Doctor} class represents a medical professional with the ability to diagnose patients,
 * prescribe medications, and manage patient data within a Clinical Decision Support System (CDSS).
 * It extends the {@link HealthcareProfessional} class, inheriting general healthcare professional attributes,
 * and adds doctor-specific attributes such as medical specialty, license number, and surgical approval.
 *
 * <p>This class provides methods to handle medical activities like diagnosing patients,
 * prescribing medication, setting symptoms, and managing patient lists.</p>
 *
 * @see HealthcareProfessional
 * @see Patient
 * @see Medication
 * @see Symptoms
 */

public class Doctor extends HealthcareProfessional {

    // Private fields for storing doctor-specific information
    private String specialty;                     // Doctor's medical specialty (e.g., cardiology, pediatrics)
    private String medicalLicenseNumber;          // Unique medical license number
    private String appointment;                   // Current appointment or position held by the doctor
    private boolean isSurgicalApproved;           // Indicates if the doctor is approved to perform surgeries
    private boolean canPrescribeMedication;       // Indicates if the doctor can prescribe medications

    /**
     * Default Constructor initializing fields with default values.
     */
    public Doctor() {
        super("", "", 0, "", "defaultPassword"); // Calls the default constructor of HealthcareProfessional
        this.specialty = "";
        this.medicalLicenseNumber = "";
        this.appointment = "";
        this.isSurgicalApproved = false;
        this.canPrescribeMedication = false;
    }

    /**
     * Parameterized Constructor to initialize a Doctor object with provided values.
     *
     * @param name Doctor's name.
     * @param id Doctor's ID.
     * @param age Doctor's age.
     * @param department Department the doctor belongs to.
     * @param password Login password for the doctor.
     * @param specialty Medical specialty of the doctor.
     * @param medicalLicenseNumber Doctor's license number.
     * @param appointment Current appointment or role.
     * @param isSurgicalApproved Indicates surgical approval status.
     * @param canPrescribeMedication Indicates prescription authority.
     */
    public Doctor(String name, String id, int age, String department, String password,
                  String specialty, String medicalLicenseNumber, String appointment,
                  boolean isSurgicalApproved, boolean canPrescribeMedication) {
        super(name, id, age, department, password);
        this.specialty = specialty;
        this.medicalLicenseNumber = medicalLicenseNumber;
        this.appointment = appointment;
        this.isSurgicalApproved = isSurgicalApproved;
        this.canPrescribeMedication = canPrescribeMedication;
    }

    /**
     * Retrieves the doctor's specialty.
     *
     * @return The medical specialty of the doctor.
     */
    public String getSpecialty() { return specialty; }

    /**
     * Sets the doctor's specialty.
     *
     * @param specialty The medical specialty to set.
     */
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    /**
     * Retrieves the doctor's medical license number.
     *
     * @return The medical license number.
     */
    public String getMedicalLicenseNumber() { return medicalLicenseNumber; }

    /**
     * Sets the doctor's medical license number.
     *
     * @param medicalLicenseNumber The license number to set.
     */
    public void setMedicalLicenseNumber(String medicalLicenseNumber) { this.medicalLicenseNumber = medicalLicenseNumber; }

    /**
     * Retrieves the doctor's current appointment or role.
     *
     * @return The appointment or role held by the doctor.
     */
    public String getAppointment() { return appointment; }

    /**
     * Sets the doctor's appointment or role.
     *
     * @param appointment The appointment or role to set.
     */
    public void setAppointment(String appointment) { this.appointment = appointment; }

    /**
     * Checks if the doctor is approved to perform surgeries.
     *
     * @return {@code true} if the doctor is approved for surgeries; {@code false} otherwise.
     */
    public boolean isSurgicalApproved() { return isSurgicalApproved; }

    /**
     * Sets the surgical approval status of the doctor.
     *
     * @param surgicalApproved {@code true} to approve for surgeries; {@code false} otherwise.
     */
    public void setSurgicalApproved(boolean surgicalApproved) { isSurgicalApproved = surgicalApproved; }

    /**
     * Checks if the doctor can prescribe medications.
     *
     * @return {@code true} if the doctor can prescribe medications; {@code false} otherwise.
     */
    public boolean canPrescribeMedication() { return canPrescribeMedication; }

    /**
     * Sets the prescription authority for the doctor.
     *
     * @param canPrescribeMedication {@code true} to grant prescription authority; {@code false} otherwise.
     */
    public void setCanPrescribeMedication(boolean canPrescribeMedication) { this.canPrescribeMedication = canPrescribeMedication; }
    /**
     * Diagnoses the patient and updates the Electronic Health Record (EHR) with the diagnosis.
     *
     * @param patient The patient to be diagnosed.
     * @param diagnosis The diagnosis provided by the doctor.
     */
    @Override
    public void diagnosePatient(Patient patient, String diagnosis) {
        patient.getEHR().setDiagnosis(diagnosis);
    }

    /**
     * Prescribes medication to the patient by adding it to their EHR.
     *
     * @param patient The patient receiving the medication.
     * @param medicine The medication being prescribed.
     */
    @Override
    public void prescribeMedication(Patient patient, Medication medicine){
        patient.getEHR().addCurrentMedications(medicine);
    }

    /**
     * Sets symptoms for a patient in their EHR.
     *
     * @param symptoms The symptoms to be recorded.
     * @param patient The patient whose symptoms are being updated.
     */
    @Override
    public void setPatientSymptoms(Symptoms symptoms, Patient patient) {
        patient.getEHR().addSymptom(symptoms);
    }

    /**
     * Assigns a list of patients to the doctor, filtered by assigned doctor ID.
     *
     * @param patients The list of patients to assign.
     */
    @Override
    public void setPatientList(List<Patient> patients) {
        super.setPatientList(patients, patient -> this.getId().equals(patient.getAssignedDoctor()));
    }

    /**
     * Displays detailed information about the doctor.
     */
    public void displayDoctorInfo() {
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + getDepartment());
        System.out.println("Specialty: " + specialty);
        System.out.println("Medical License: " + medicalLicenseNumber);
        System.out.println("Appointment: " + appointment);
        System.out.println("Surgical Approval: " + (isSurgicalApproved ? "Yes" : "No"));
        System.out.println("Can Prescribe Medication: " + (canPrescribeMedication ? "Yes" : "No"));
    }
}
