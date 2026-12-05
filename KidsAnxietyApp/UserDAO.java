import java.sql.*;

public class UserDAO {
    
    // Saves a new user, returns true if it worked, false if failed
    public static boolean createUser(String username, String hash, String salt, String role) {
        
        String sql = "INSERT INTO Users (username, password_hash, salt, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, hash);
            pstmt.setString(3, salt);
            pstmt.setString(4, role);
            pstmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
