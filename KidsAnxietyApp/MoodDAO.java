import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MoodDAO {
    
    // Saves one mood for one child. Returns true if it worked
    public static boolean saveMood(int childId, int moodValue) {
        String sql = "INSERT INTO MoodEntries (child_id, mood_value, created_at) VALUES (?, ?, ?)";

        // Timestamp as text, formatted the same as old text files
        String now = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyy-MM-dd HH:mm:ss"));

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, childId);
            pstmt.setInt(2, moodValue);
            pstmt.setString(3, now);
            pstmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
    }
    } 
}
