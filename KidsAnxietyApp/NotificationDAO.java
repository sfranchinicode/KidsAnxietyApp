import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotificationDAO {
    
    // Saves notifications
    public static boolean saveNotification(int parentId, int childId, String message) {
        String sql = "INSERT INTO Notifications (parent_id, child_id, message, created_at) VALUES (?, ?, ?, ?)";

                // Timestamp as text, formatted the same as old text files
        String now = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, parentId);
            pstmt.setInt(2, childId);
            pstmt.setString(3, message);
            pstmt.setString(4, now);
            pstmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
}
