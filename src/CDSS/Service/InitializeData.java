package CDSS.Service;

import CDSS.Core.Alert;
import CDSS.Core.ClinicalGuideline;
import CDSS.Core.Medication;
import CDSS.Patient.ElectronicHealthRecord;
import CDSS.Patient.Patient;
import CDSS.Patient.Symptoms;
import CDSS.Patient.VitalSigns;
import CDSS.User.Admin;
import CDSS.User.Doctor;
import CDSS.User.Nurse;

import java.time.LocalDate;
import java.util.*;

/**
 * The InitializeData class provides static methods to generate sample/dummy data for patients,
 * healthcare professionals, medications, symptoms, clinical guidelines, and alerts.
 * This class is use for initializing the system with pre-set datasets for testing and demonstration purposes.
 */
public class InitializeData {
    /**
     * It generates a list of patients with their personal details and medical records.
     *
     * @return List of patients with initialized data.
     */
    public static List<Patient> generatePatients(){
        List<Patient> patients = initializePatientList();
        populatePatientEHR(patients);
        return patients;
    }
    /**
     * Initializes a list of patients with personal and demographic information.
     *
     * @return List of patients with basic personal data.
     */
    private static List<Patient> initializePatientList() {
        List<Patient> patients = new ArrayList<>();

        patients.add(new Patient("P001", "John Doe", LocalDate.of(1985, 5, 20), 'M', "Diabetic", "N001", "D003",
                180, 75, "O+", "123 CDSS.Main.Main.CDSS.Main.Main St, NY", 98765432, "Engineer", "Asian", "johndoe@example.com", "Cardiology"));

        patients.add(new Patient("P002", "Jane Smith", LocalDate.of(1990, 8, 15), 'F', "Hypertensive", "N001", "D002",
                165, 60, "A-", "456 Elm St, CA", 87654321, "Teacher", "Caucasian", "janesmith@example.com", "Neurology"));

        patients.add(new Patient("P003", "Alice Johnson", LocalDate.of(1975, 12, 5), 'F', "Asthmatic", "N002", "D002",
                158, 55, "B+", "789 Pine St, TX", 76543210, "Nurse", "Hispanic", "alicej@example.com", "Pulmonology"));

        patients.add(new Patient("P004", "Bob Brown", LocalDate.of(2000, 3, 10), 'M', "Allergic to Penicillin", "N002", "D002",
                172, 68, "AB-", "321 Oak St, FL", 65432109, "Student", "African American", "bobb@example.com", "Allergy"));

        patients.add(new Patient("P005", "Charlie Davis", LocalDate.of(1995, 11, 25), 'F', "Heart Condition", "N003", "D001",
                170, 65, "O-", "159 Maple St, AZ", 54321098, "Lawyer", "Caucasian", "charlied@example.com", "Cardiology"));

        patients.add(new Patient("P006", "Diana Evans", LocalDate.of(1988, 7, 30), 'F', "Pregnant", "N003", "D002",
                160, 58, "A+", "753 Cedar St, WA", 43210987, "Artist", "Asian", "dianae@example.com", "Obstetrics"));

        patients.add(new Patient("P007", "Edward Harris", LocalDate.of(1965, 4, 2), 'M', "Chronic Kidney Disease", "N001", "D003",
                175, 80, "B-", "357 Birch St, CO", 32109876, "Retired", "Caucasian", "edwardh@example.com", "Nephrology"));

        patients.add(new Patient("P008", "Fiona Green", LocalDate.of(1992, 9, 18), 'F', "Anemic", "N004", "D004",
                168, 62, "AB+", "951 Spruce St, NV", 21098765, "Chef", "Hispanic", "fionag@example.com", "Hematology"));

        patients.add(new Patient("P009", "George King", LocalDate.of(1980, 1, 22), 'M', "Gluten Intolerance", "N001", "D003",
                178, 74, "O-", "852 Willow St, IL", 10987654, "Scientist", "Caucasian", "georgek@example.com", "Gastroenterology"));

        patients.add(new Patient("P010", "Hannah Lee", LocalDate.of(1978, 6, 14), 'F', "Thyroid Disorder", "N003", "D001",
                162, 57, "A-", "159 Redwood St, MI", 19876543, "Pharmacist", "Asian", "hannahl@example.com", "Endocrinology"));

        return patients;


    }
    /**
     * Populates each patient's Electronic Health Record (EHR) with medical details including allergies, medications,
     * medical history, vital signs, and clinical notes.
     *
     * @param patients List of patients with EHRs will be populated.
     */
    private static void populatePatientEHR(List<Patient> patients) {
        String[] allergyOptions = {"Peanuts", "Dust", "Pollen", "Shellfish", "Latex", "Gluten", "Penicillin"};
        String[] medicalHistoryOptions = {"Hypertension", "Diabetes", "Asthma", "Arthritis", "Obesity"};
        String[] labResultsOptions = {"CBC: Normal", "Lipid Panel: Elevated", "Blood Glucose: High", "Hemoglobin: Low", "Thyroid: Normal"};
        String[] imagingOptions = {"X-Ray", "MRI", "CT Scan", "Ultrasound", "PET Scan"};
        String[] clinicalNotesOptions = {
                "Patient complains of headache.",
                "No significant issues.",
                "Follow-up needed in 2 weeks.",
                "Patient is recovering well.",
                "Monitor blood pressure closely."
        };
        String[] pastSurgeriesOptions = {"Appendectomy", "Gallbladder Removal", "Knee Replacement", "Cataract Surgery", "Hernia Repair"};
        String[] vaccinationOptions = {"COVID-19 Vaccine", "Influenza Vaccine", "Hepatitis B Vaccine", "Tetanus Booster", "Measles, Mumps, Rubella (MMR) Vaccine"};

        Random random = new Random();
        for (int i = 0; i < patients.size(); i++) {
            ElectronicHealthRecord electronicHealthRecord = new ElectronicHealthRecord();
            electronicHealthRecord.setAllergies(getRandomSublist(Arrays.asList(allergyOptions), random));
            if (i != 9) {
                electronicHealthRecord.setCurrentMedications(generateMedication());
            }
            electronicHealthRecord.setMedicalHistory(getRandomSublist(Arrays.asList(medicalHistoryOptions), random));
            electronicHealthRecord.setPastSurgeries(getRandomSublist(Arrays.asList(pastSurgeriesOptions), random, 1, 2));
            electronicHealthRecord.setVaccinationRecord(getRandomSublist(Arrays.asList(vaccinationOptions), random, 1, 2));

            electronicHealthRecord.setVitalSigns(generateRandomVitalSigns(random));
            electronicHealthRecord.setLabResults(getRandomSublist(Arrays.asList(labResultsOptions), random));
            electronicHealthRecord.setImagingRecords(getRandomSublist(Arrays.asList(imagingOptions), random));
            electronicHealthRecord.setClinicalNotes(clinicalNotesOptions[random.nextInt(clinicalNotesOptions.length)]);

            int numSymptoms = new Random().nextInt(2) + 1; // Randomly select 1 or 2 symptoms

            electronicHealthRecord.setSymptoms(generateSymptoms().subList(0, numSymptoms));
            patients.get(i).setEHR(electronicHealthRecord);
        }
    }
    /**
     * Generates random vital signs for a patient including temperature, blood pressure, heart rate, and respiratory rate.
     *
     * @param random Random object for generating random values.
     * @return VitalSigns object with randomly generated data.
     */
    private static VitalSigns generateRandomVitalSigns(Random random) {
        int systolic = random.nextInt(51) + 90;
        int diastolic = random.nextInt(31) + 60;
        double temperature = 36.0 + random.nextDouble() * 1.5;
        temperature = Math.round(temperature * 10.0) / 10.0;
        int heartRate = random.nextInt(41) + 60;
        int respiratoryRate = random.nextInt(11) + 12;
        return new VitalSigns(temperature, heartRate, systolic, diastolic, respiratoryRate);
    }
    /**
     * Generates a list of sample nurses with personal and professional information.
     *
     * @return List of Nurse objects with initialized data.
     */
    public static List<Nurse> generateNurse(){
        // Creating a list to store nurse objects
        List<Nurse> nurses = new ArrayList<>();

        // Adding nurse objects with Singapore Nursing License Numbers
        nurses.add(new Nurse("Emily Carter", "N001", 30, "Pediatrics", "password123",
                "Pediatric Nurse", "Ward A", true, "RN-2023-00123"));

        nurses.add(new Nurse("Michael Roberts", "N002", 45, "Emergency", "securePass456",
                "Emergency Nurse", "ER", true, "RN-2020-00567"));

        nurses.add(new Nurse("Sophia Martinez", "N003", 37, "ICU", "nurseICU007",
                "Critical Care Nurse", "ICU Ward 2", true, "RN-2019-00289"));

        nurses.add(new Nurse("Daniel Lee", "N004", 50, "Oncology", "oncoNursePass",
                "Oncology Nurse", "Cancer Treatment Center", false, "EN-2018-00745"));

        nurses.add(new Nurse("Anna Brown", "N005", 28, "Maternity", "maternityNurse001",
                "Maternity Nurse", "Labor & Delivery", true, "RN-2021-00321"));

        return nurses;
    }

    /**
     * Generates a list of sample doctors with personal and professional information.
     *
     * @return List of Doctor objects with initialized data.
     */
    public static List<Doctor> generateDoctor(){
        // Creating a list to store doctor objects
        List<Doctor> doctors = new ArrayList<>();

        // Adding doctor objects with Singapore Medical License Numbers
        doctors.add(new Doctor(
                "Dr. John Smith", "D001", 45, "Cardiology", "password123",
                "Cardiologist", "M03797D", "Specialist",
                false, true
        ));

        doctors.add(new Doctor(
                "Dr. Emily Davis", "D002", 38, "Neurology", "neuroPass456",
                "Neurologist", "M04385J", "Specialist",
                false, true
        ));

        doctors.add(new Doctor(
                "Dr. Michael Thompson", "D003", 50, "Orthopedics", "orthoSecure789",
                "Orthopedic Surgeon", "M06350I", "Surgeon",
                true, true
        ));

        doctors.add(new Doctor(
                "Dr. Sarah Johnson", "D004", 33, "Pediatrics", "pedsPass001",
                "Pediatrician", "M05289H", "General Practitioner",
                false, true
        ));

        doctors.add(new Doctor(
                "Dr. William Brown", "D005", 55, "Oncology", "oncologyMaster007",
                "Oncologist", "M01523F", "Medical Director",
                false, true
        ));

        return doctors;
    }

    public static List<Admin> generateAdmin(){
        // Creating a list to store doctor objects
        List<Admin> admin = new ArrayList<>();
        admin.add(new Admin(
                "Limpeh Admin", "A001", 23, "Admin", "password123"
        ));

        return admin;
    }

    /**
     * Returns a random sublist from the provided list.
     *
     * @param list The original list.
     * @param random Random object for shuffling.
     * @return A random sublist of the original list.
     */
    private static List<String> getRandomSublist(List<String> list, Random random) {
        List<String> copy = new ArrayList<>(list);
        Collections.shuffle(copy, random);
        int count = random.nextInt(copy.size() + 1); // count between 0 and list.size()
        return copy.subList(0, count);
    }
    /**
     * Returns a random sublist from the provided list with a specified range.
     *
     * @param list The original list.
     * @param random Random object for shuffling.
     * @param min Minimum number of elements in the sublist.
     * @param max Maximum number of elements in the sublist.
     * @return A random sublist of the original list.
     */
    private static List<String> getRandomSublist(List<String> list, Random random, int min, int max) {
        List<String> copy = new ArrayList<>(list);
        Collections.shuffle(copy, random);
        int count = random.nextInt((max - min) + 1) + min;
        return copy.subList(0, Math.min(count, copy.size()));
    }
    /**
     * Generates a list of sample medications with detailed information.
     *
     * @return List of Medication objects with initialized data.
     */
    public static List <Medication> generateMedication(){
        List<Medication> medicationList = new ArrayList<>();
        medicationList.add(new Medication(
                "Paracetamol", "C001", "M001", 500.0,
                "Drowsiness, Nausea", "Tylenol", 500, "Twice a Day",
                "1000mg", 100, false, "Johnson & Johnson", "B001",
                LocalDate.of(2023, 1, 15), LocalDate.of(2025, 1, 15)
        ));

        medicationList.add(new Medication(
                "Aspirin", "C002", "M002", 325.0,
                "Bleeding, Stomach Pain", "Bayer", 325, "Once a Day",
                "325mg", 80, false, "Bayer Pharmaceuticals", "B002",
                LocalDate.of(2022, 11, 10), LocalDate.of(2024, 11, 10)
        ));

        medicationList.add(new Medication(
                "Furosemide", "C003", "M003", 40.0,
                "Dehydration, Low Blood Pressure", "Lasix", 40, "Once a Day",
                "80mg", 60, true, "Sanofi", "B003",
                LocalDate.of(2023, 6, 5), LocalDate.of(2025, 6, 5)
        ));
        return medicationList;
    }
    /**
     * Generates a list of sample symptoms with associated severity, duration, and notes.
     *
     * @return List of Symptoms objects with initialized data.
     */
    public static List <Symptoms> generateSymptoms(){
        List<Symptoms> symptomsList = new ArrayList<>();

        // Common Cold / Flu Symptoms
        symptomsList.add(new Symptoms("Fever, chills, body aches", 6, 5, "Patient has flu-like symptoms, monitor temperature."));
        symptomsList.add(new Symptoms("Sore Throat", 4, 3, "Recommend warm fluids and throat lozenges."));
        symptomsList.add(new Symptoms("Runny Nose, Nasal Congestion", 3, 4, "May be allergic reaction or viral infection."));

        // Respiratory Issues
        symptomsList.add(new Symptoms("Chest Pain", 8, 2, "Check for possible heart conditions or respiratory infections."));
        symptomsList.add(new Symptoms("Difficulty Breathing", 9, 1, "Emergency! Consider asthma attack, pneumonia, or COVID-19."));
        symptomsList.add(new Symptoms("Chronic Cough", 5, 10, "Check for tuberculosis or bronchitis."));

        // Neurological Symptoms
        symptomsList.add(new Symptoms("Severe Headache", 7, 2, "Possible migraine or tension headache. Consider CT scan if persistent."));
        symptomsList.add(new Symptoms("Dizziness, Light headedness", 6, 1, "Check for dehydration or inner ear issues."));
        symptomsList.add(new Symptoms("Loss of Consciousness",  10, 0, "Medical emergency. Check for head trauma or stroke."));

        // Digestive Issues
        symptomsList.add(new Symptoms("Nausea and Vomiting", 5, 1, "Check for food poisoning or stomach flu."));
        symptomsList.add(new Symptoms("Severe Abdominal Pain", 9, 2, "Possible appendicitis or pancreatitis."));
        symptomsList.add(new Symptoms("Constipation", 3, 4, "Encourage fiber-rich diet and hydration."));

        // Cardiovascular Symptoms
        symptomsList.add(new Symptoms("Rapid or Irregular Heartbeat", 8, 1, "Possible arrhythmia, conduct ECG."));
        symptomsList.add(new Symptoms("Swelling in Legs and Ankles", 6, 5, "Check for heart failure or kidney disease."));
        symptomsList.add(new Symptoms("Extreme Fatigue", 5, 7, "Could indicate anemia or chronic fatigue syndrome."));

        // COVID-19 Specific Symptoms
        symptomsList.add(new Symptoms("Loss of Taste and Smell", 4, 14, "Check for COVID-19 infection."));
        symptomsList.add(new Symptoms("Persistent Dry Cough", 6, 10, "Monitor for COVID-19 or other respiratory infections."));

        // Skin and Musculoskeletal Symptoms
        symptomsList.add(new Symptoms("Skin Rash or Itching", 4, 3, "Could indicate allergic reaction or dermatitis."));
        symptomsList.add(new Symptoms("Joint Pain and Swelling", 6, 5, "Possible arthritis or autoimmune disorder."));
        symptomsList.add(new Symptoms("Muscle Weakness", 7, 3, "Check for neurological or muscular disorders."));

        return symptomsList;
    }
    /**
     * Generates a list of clinical guidelines with placeholder data.
     * Each guideline includes details such as ID, title, description, duration, category,
     * source, URL, date of publication, additional notes, and risk level.
     *
     * @return List of ClinicalGuideline objects containing clinical guideline data.
     */
    public static List <ClinicalGuideline> generateClinicalGuideLine(){
        List <ClinicalGuideline> clinicalGuidelines = new ArrayList<>();
        // Clinical Guidelines with Placeholder Data
        clinicalGuidelines.add(new ClinicalGuideline(
                // Clinical Guideline for Paracetamol
                "C001", "Administer Paracetamol with food",
                "Paracetamol is generally safe for all patients, but it should be taken with food to prevent stomach discomfort. "
                        +"Monitor liver function in patients with chronic liver disease or those taking high doses.",
                5, "Medication", "World Health Organization (WHO)",
                "www.placeholder-url.com/paracetamol-guideline",LocalDate.of(2023,5,19),
                "Monitor liver enzymes in high-risk patients.", "LOW"));
        // Clinical Guideline for Aspirin
        clinicalGuidelines.add(new  ClinicalGuideline(
                "C002", "Administer Aspirin Carefully",
                "Aspirin is safe for general use but should be avoided in children due to Reye’s syndrome risk. "
                        + "Monitor bleeding risk in patients with clotting disorders.",
                0, "Medication", "American Heart Association (AHA)",
                "www.placeholder-url.com/aspirin-guideline",LocalDate.of(2023,5,19),
                "Check platelet count in patients before long-term use.", "MEDIUM"
        ));
        // Clinical Guideline for Furosemide
        clinicalGuidelines.add( new ClinicalGuideline(
                "C003", "Administer Furosemide through the mouth",
                "Furosemide is a loop diuretic that can cause dehydration and electrolyte imbalances. "
                        + "Monitor blood pressure and kidney function in long-term use.",
                90, "Medication", "National Kidney Foundation",
                "www.placeholder-url.com/furosemide-guideline", LocalDate.of(2023,5,19),
                "Monitor electrolyte levels every 48 hours in high-risk patients.", "HIGH"
        ));
        // Clinical Guideline for Viral Pharyngitis
        clinicalGuidelines.add( new ClinicalGuideline(
                "C004", "Viral Pharyngitis",
                "Common symptoms include sore throat, runny nose, cough, and mild fever. "
                        + "Self-limiting in most cases; antibiotics are not recommended.",
                0, "Symptom", "Centers for Disease Control (CDC)",
                "www.placeholder-url.com/viral-pharyngitis", LocalDate.of(2023,5,19),
                "Recommend rest, hydration, and symptomatic relief with analgesics.", "LOW"
        ));
        // Clinical Guideline for Strep Throat
        clinicalGuidelines.add( new ClinicalGuideline(
                "C005", "Strep Throat (Bacterial Pharyngitis)",
                "Characterized by sore throat, high fever, swollen tonsils, and absence of cough. "
                        + "Requires rapid strep test or throat culture before starting antibiotics.",
                0, "Symptom", "Centers for Disease Control (CDC)",
                "www.placeholder-url.com/strep-throat", LocalDate.of(2023,5,19),
                "Treat with 10-day course of penicillin or amoxicillin. Monitor symptoms closely.", "MEDIUM"
        ));
        // Clinical Guideline for Tonsillitis
        clinicalGuidelines.add(new ClinicalGuideline(
                "C006", "Tonsillitis",
                "Severe sore throat, difficulty swallowing, and swollen tonsils. "
                        + "Can be viral or bacterial; clinical evaluation is needed.",
                0, "Symptom", "American Academy of Otolaryngology",
                "www.placeholder-url.com/tonsillitis", LocalDate.of(2023,5,19),
                "If bacterial, consider antibiotics; if recurrent, assess for tonsillectomy.", "MEDIUM"
        ));
        // Clinical Guideline for Possible Heart Condition
        clinicalGuidelines.add(new ClinicalGuideline(
                "C007", "Possible Heart Condition",
                "Symptoms include chest pain, shortness of breath, dizziness, and palpitations. "
                        + "Requires immediate ECG and clinical evaluation.",
                120, "Cardiology", "American College of Cardiology (ACC)",
                "www.placeholder-url.com/chest-pain-guideline",LocalDate.of(2023,5,19),
                "Urgent referral for cardiology evaluation and stress testing.", "CRITICAL"
        ));
        return clinicalGuidelines;
    }

    /**
     * Generates a list of alerts related to clinical guidelines.
     * Each alert includes details such as clinical guideline ID, alert ID, message, priority level,
     * category, date created, and additional notes.
     *
     * @return List of Alert objects containing alert data.
     */
    public static List <Alert> generateAlert(){
        List<Alert> alert = new ArrayList<>();
        alert.add(new Alert(
                "C003","A001","Please take Patient BP",3,"Administer",new Date(),"")
                );
        return alert;
    }

}
