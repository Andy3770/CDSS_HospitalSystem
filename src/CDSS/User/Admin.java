package CDSS.User;

import CDSS.Patient.Patient;

import java.util.List;

public class Admin extends HealthcareProfessional  {
    public Admin(String name, String id, int age, String department, String password) {
        super(name, id, age, department, password);
    }

    @Override
    public void setPatientList(List<Patient> patients) {

    }
}
