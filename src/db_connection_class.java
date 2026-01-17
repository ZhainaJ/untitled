import java.sql.Connection;
import java.sql.DriverManager;

public class db_connection_class {
    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "19102015"
        );
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
}
