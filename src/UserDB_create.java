import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.*;



public class UserDB_create {
    public static void createUser(String username, String email) {
        String sql = "INSERT INTO users(username, email) VALUES (?, ?)";
        try (Connection conn = db_connection_class.connect();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, email);
        ps.executeUpdate();
        } catch (Exception e) {
        e.printStackTrace();
        }
    }

    public static void readUsersSortedByName() {
        String sql = "SELECT * FROM users ORDER BY username ASC";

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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateUser(int id, String email) {
        String sql = "UPDATE users SET email = ? WHERE id = ?";

        try (Connection conn = db_connection_class.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = db_connection_class.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
