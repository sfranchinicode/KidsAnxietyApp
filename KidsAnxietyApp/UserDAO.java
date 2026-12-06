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

    // Returns the matching User, or null if no such username exists
    public static User findByUsername(String username) {
        
        String sql = "SELECT user_id, username, password_hash, salt, role " + 
                     "FROM Users WHERE username = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);

            try (ResultSet rs = pstmt.executeQuery()) {
                // Username is UNIQUE so only need to check once
                if (rs.next()) {
                    return new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        rs.getString("salt"),
                        rs.getString("role")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // If not found or something went wrong
        return null; 
    }
}
