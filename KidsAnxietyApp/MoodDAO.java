import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MoodDAO {
    
    // Saves one mood for one child. Returns true if it worked
    public static boolean saveMood(int childId, int moodValue) {
        String sql = "INSERT INTO MoodEntries (child_id, mood_value, created_at) VALUES (?, ?, ?)";

        // Timestamp as text, formatted the same as old text files
        String now = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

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

    // Returns up to the 5 most recent mood scores, newest first
    public static ArrayList<Integer> getRecentMoods(int childId) {
        ArrayList<Integer> moods = new ArrayList<>();

        String sql = "SELECT mood_value FROM MoodEntries " +
                     "WHERE child_id = ? " +
                     "ORDER BY created_at DESC " +
                     "LIMIT 5";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, childId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    moods.add(rs.getInt("mood_value")); 
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return moods;
    }

    // Returns the average mood score for a child, or 0 if there are no moods
    public static double getAverageMood(int childId) {
        String sql = "SELECT AVG(mood_value) " +
                     "FROM MoodEntries " +
                     "WHERE child_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, childId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
