import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Central PostgreSQL connection configuration. Credentials are supplied only through environment variables. */
public final class DBConnection {
    private DBConnection() {}

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        if (url == null || url.isBlank() || user == null || user.isBlank() || password == null || password.isBlank()) {
            throw new SQLException("Database configuration is missing. Set DB_URL, DB_USER and DB_PASSWORD environment variables.");
        }
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(url, user, password);
    }
}

