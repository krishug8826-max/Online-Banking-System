import org.mindrot.jbcrypt.BCrypt;

public final class PasswordUtil {
    private PasswordUtil() {}

    public static String hash(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(12));
    }

    public static boolean verifyAndUpgrade(String rawPassword, String storedPassword,
                                           java.sql.Connection connection, String username)
            throws java.sql.SQLException {
        if (storedPassword == null) return false;
        boolean isBcrypt = storedPassword.startsWith("$2a$") ||
                          storedPassword.startsWith("$2b$") ||
                          storedPassword.startsWith("$2y$");
        boolean valid = isBcrypt ? BCrypt.checkpw(rawPassword, storedPassword)
                                : storedPassword.equals(rawPassword);
        if (valid && !isBcrypt) {
            try (java.sql.PreparedStatement ps = connection.prepareStatement(
                    "UPDATE users SET password=? WHERE username=?")) {
                ps.setString(1, hash(rawPassword));
                ps.setString(2, username);
                ps.executeUpdate();
            }
        }
        return valid;
    }
}
