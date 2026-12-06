import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Opens database connections. Credentials are read from environment variables, so no
 * password is stored in the code:
 *   DB_URL      (default jdbc:postgresql://localhost:5432/socialmedia_db)
 *   DB_USER     (default postgres)
 *   DB_PASSWORD (default empty)
 */
public class db_connection_class {

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? fallback : value;
    }

    /** Throws SQLException instead of returning null, so callers get a clear error message. */
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(
                env("DB_URL", "jdbc:postgresql://localhost:5432/socialmedia_db"),
                env("DB_USER", "postgres"),
                env("DB_PASSWORD", ""));
    }
}
