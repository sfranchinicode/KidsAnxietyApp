import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JournalDAO {
    
    // Saves journal entry
    public static boolean saveEntry(int childId, String entryText) {
        String sql = "INSERT INTO JournalEntries (child_id, entry_text, created_at) VALUES (?, ?, ?)";

        // Timestamp as text, formatted the same as old text files
        String now = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, childId);
            pstmt.setString(2, entryText);
            pstmt.setString(3, now);
            pstmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
}
