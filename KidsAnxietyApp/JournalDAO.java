import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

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

    // Get journal entries
    public static ArrayList<String> getEntryTexts(int childId) {
        ArrayList<String> entries = new ArrayList<>();

        String sql = "SELECT entry_text " + 
                     "FROM JournalEntries " +
                     "WHERE child_id = ? " +
                     "ORDER BY created_at DESC";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, childId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(rs.getString("entry_text"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return entries;
    }

    // Get last entry time
    public static String getLastEntryTime(int childId) {
        
        String sql = "SELECT created_at " +
                     "FROM JournalEntries " +
                     "WHERE child_id = ? " +
                     "ORDER BY created_at DESC " +
                     "LIMIT 1";
        
        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, childId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("created_at");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
