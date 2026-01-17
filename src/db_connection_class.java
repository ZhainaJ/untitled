import java.sql.Connection;
import java.sql.DriverManager;

public class db_connection_class {
    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5433/socialmedia_db_OPP", // <--- correct DB name
                    "postgres",          // your DB username
                    "199696zh"      // your DB password
            );

        } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
}
