package CDSS.Service;

import CDSS.User.Admin;
import CDSS.User.Doctor;
import CDSS.User.Nurse;

/**
 * The {@code UserService} interface defines the contract for authenticating users within
 * the Clinical Decision Support System (CDSS). This includes methods for verifying the
 * credentials of both {@link Nurse} and {@link Doctor} users.
 *
 * <p>Implementing classes are responsible for handling the actual authentication logic,
 * such as verifying usernames and passwords against a database or other credential store.</p>
 *
 * <p>Example implementations might include connecting to an LDAP server, a SQL database,
 * or using in-memory user stores for testing purposes.</p>
 *
 * @see Nurse
 * @see Doctor
 */
public interface UserService {

    /**
     * Authenticates a nurse based on the provided credentials.
     *
     * @param username The username provided by the nurse during login.
     * @param password The password provided by the nurse during login.
     * @return A {@link Nurse} object if authentication is successful; {@code null} if authentication fails.
     */
    Nurse authenticateNurse(String username, String password);

    /**
     * Authenticates a doctor based on the provided credentials.
     *
     * @param username The username provided by the doctor during login.
     * @param password The password provided by the doctor during login.
     * @return A {@link Doctor} object if authentication is successful; {@code null} if authentication fails.
     */
    Doctor authenticateDoctor(String username, String password);

    Admin authenticateAdmin(String username, String password);
}
