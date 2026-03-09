package CDSS.Page;

import CDSS.Audit.AuditManager;
import CDSS.Service.Account;
import CDSS.Service.UserServiceImpl;
import CDSS.User.HealthcareProfessional;
import CDSS.Utils.InputValidator;

/**
 * The LoginPage class handles the authentication process for healthcare professionals.
 * It validates user credentials and determines whether the user is a nurse or a doctor.
 * Successful or failed login attempts are logged using the AuditManager.
 */
public class LoginPage {

    /**
     * Authenticates a healthcare professional based on entered username and password.
     * Determines if the user is a Nurse or Doctor based on their username prefix ('N' or 'D').
     * Logs the outcome of the login attempt using the AuditManager.
     *
     * @param authenticatedHealthcareProfessional Initially null, will hold the authenticated user once login is successful.
     * @param manager The AuditManager responsible for logging login attempts.
     * @return The authenticated HealthcareProfessional object upon successful login.
     */
    public HealthcareProfessional login(HealthcareProfessional authenticatedHealthcareProfessional, AuditManager manager) {
        Account account = new Account(new UserServiceImpl());  // Account object with user service implementation

        System.out.println("\n===== Login CDSS =====\n");  // Display login page header

        // Continue prompting the user until successful login
        while (authenticatedHealthcareProfessional == null) {
            String enteredUsername = InputValidator.getValidStringInput("Enter Username: ");  // Prompt for username
            String enteredPassword = InputValidator.getValidStringInput("Enter Password: ");  // Prompt for password

            // Check if the username indicates a Nurse (starts with 'N') or Doctor (starts with 'D')
            if (enteredUsername.toUpperCase().charAt(0) == 'N') {
                authenticatedHealthcareProfessional = account.checkNurseCredentials(enteredUsername.toUpperCase(), enteredPassword);
            } else if (enteredUsername.toUpperCase().charAt(0) == 'D') {
                authenticatedHealthcareProfessional = account.checkDoctorCredentials(enteredUsername.toUpperCase(), enteredPassword);
            } else if (enteredUsername.toUpperCase().charAt(0) == 'A') {
                authenticatedHealthcareProfessional = account.checkAdminCredentials(enteredUsername.toUpperCase(), enteredPassword);
            }

            // Handle login failure
            if (authenticatedHealthcareProfessional == null) {
                System.out.println("❌ Login failed. Please check your username and password and try again.\n");
                manager.logAction("NIL", "LOGIN", "System", "FAILED");  // Log failed login attempt
            } else {
                // Successful login
                System.out.println("✅ Login successful. Welcome, " + authenticatedHealthcareProfessional.getName() + "!");
                manager.logAction(authenticatedHealthcareProfessional.getId(), "LOGIN", "System", "SUCCESS");  // Log successful login
            }
        }
        return authenticatedHealthcareProfessional;  // Return the authenticated user
    }

}
