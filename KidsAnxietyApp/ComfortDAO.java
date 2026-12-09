import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ComfortDAO {
    
    // Saves comfort responses
    public static boolean saveRequest(int childId, String requestText) {
        String sql = "INSERT INTO ComfortResponses (child_id, request_text, created_at) VALUES (?, ?, ?)";

        // Timestamp as text, formatted the same as old text files
        String now = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, childId);
            pstmt.setString(2, requestText);
            pstmt.setString(3, now);
            pstmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
}
