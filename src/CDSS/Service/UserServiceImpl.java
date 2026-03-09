package CDSS.Service;

import CDSS.User.Admin;
import CDSS.User.Doctor;
import CDSS.User.Nurse;

import java.util.List;

/**
 * Implementation of the UserService interface providing authentication services
 * for nurses and doctors.
 */
public class UserServiceImpl implements UserService {

    /**
     * Authenticates a nurse by comparing the provided username and password with stored data.
     *
     * @param username The username provided by the nurse.
     * @param password The password provided by the nurse.
     * @return A Nurse object if authentication is successful; null otherwise.
     */
    @Override
    public Nurse authenticateNurse(String username, String password) {
        List<Nurse> nurses = InitializeData.generateNurse();  // Retrieve list of nurses
        for (Nurse nurse : nurses) {
            if (nurse.getId().equals(username) && nurse.verifyLogin(password)) {
                System.out.println("\nLogin successful!");
                return nurse;
            }
        }
        return null;  // Return null if authentication fails
    }

    /**
     * Authenticates a doctor by comparing the provided username and password with stored data.
     *
     * @param username The username provided by the doctor.
     * @param password The password provided by the doctor.
     * @return A Doctor object if authentication is successful; null otherwise.
     */
    @Override
    public Doctor authenticateDoctor(String username, String password) {
        List<Doctor> doctors = InitializeData.generateDoctor();  // Retrieve list of doctors
        for (Doctor doctor : doctors) {
            if (doctor.getId().equals(username) && doctor.verifyLogin(password)) {
                System.out.println("\nLogin successful!");
                return doctor;
            }
        }
        return null;  // Return null if authentication fails
    }

    @Override
    public Admin authenticateAdmin(String username, String password) {
        List<Admin> admins = InitializeData.generateAdmin();  // Retrieve list of doctors
        for (Admin admin : admins) {
            if (admin.getId().equals(username) && admin.verifyLogin(password)) {
                System.out.println("\nLogin successful!");
                return admin;
            }
        }
        return null;  // Return null if authentication fails
    }
}