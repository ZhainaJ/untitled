import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDB_create {
    public static void createUser(String username, String email) {
        String sql = "INSERT INTO users_socialmedia(username, email) VALUES (?, ?)";
        try (Connection conn = db_connection_class.connect();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, email);
        ps.executeUpdate();
        System.out.println("Done.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void readUsersSortedByName() {
        String sql = "SELECT * FROM users_socialmedia ORDER BY username ASC";

        try (
                Connection conn = db_connection_class.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("username") + " " +
                                rs.getString("email")
                );
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void updateUser(String username, String email) {
        String sql = "UPDATE users_socialmedia SET email = ? WHERE username = ?";

        try (Connection conn = db_connection_class.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, username);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Done." : "Nothing changed: no matching record.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void deleteUser(int id) {
        String sql = "DELETE FROM users_socialmedia WHERE id = ?";

        try (Connection conn = db_connection_class.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Done." : "Nothing changed: no matching record.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }


}
