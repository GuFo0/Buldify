package util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtils {

    /**
     * Hashes a plain-text password using BCrypt.
     * A salt is automatically generated and included in the resulting hash.
     *
     * @param plaintextPassword The password to hash.
     * @return The BCrypt hash string.
     */
    public static String hashPassword(String plaintextPassword) {
        return BCrypt.hashpw(plaintextPassword, BCrypt.gensalt());
    }

    /**
     * Verifies a plain-text password against a stored BCrypt hash.
     *
     * @param plaintextPassword The password the user entered.
     * @param hashedPassword    The hash retrieved from the database.
     * @return true if the password matches the hash, false otherwise.
     */
    public static boolean checkPassword(String plaintextPassword, String hashedPassword) {
        if (hashedPassword == null || !hashedPassword.startsWith("$2a$")) {
            // Protect against invalid hashes in the database
            return false;
        }
        return BCrypt.checkpw(plaintextPassword, hashedPassword);
    }
}