package CDSS.Service;

import CDSS.User.Admin;
import CDSS.User.Doctor;
import CDSS.User.Nurse;

/**
 * The {@code Account} class provides methods to authenticate users, specifically nurses and doctors,
 * by leveraging the {@link UserService}. It abstracts the authentication logic to ensure separation
 * of concerns between user management and authentication processes.
 *
 * <p>This class requires a {@code UserService} instance to perform authentication.
 * It supports credential validation for both {@code Nurse} and {@code Doctor} users.</p>
 *
 * @see UserService
 * @see Nurse
 * @see Doctor
 */

public class Account {

    // UserService instance for handling authentication processes
    private final UserService userService;

    /**
     * Constructor to initialize Account with a UserService dependency.
     *
     * @param userService The service used for user authentication.
     */
    public Account(UserService userService) {
        this.userService = userService;
    }

    /**
     * Validates nurse credentials using the UserService.
     *
     * @param username The username provided by the nurse.
     * @param password The password provided by the nurse.
     * @return Nurse object if authentication is successful; null otherwise.
     */
    public Nurse checkNurseCredentials(String username, String password) {
        return userService.authenticateNurse(username, password);
    }

    /**
     * Validates doctor credentials using the UserService.
     *
     * @param username The username provided by the doctor.
     * @param password The password provided by the doctor.
     * @return Doctor object if authentication is successful; null otherwise.
     */
    public Doctor checkDoctorCredentials(String username, String password) {
        return userService.authenticateDoctor(username, password);
    }

    public Admin checkAdminCredentials(String username, String password) {
        return userService.authenticateAdmin(username, password);
    }
}
