import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    
    // jdbc:sqlite is saying use the SQLite driver
    private static final String URL = "jdbc:sqlite:kidsapp.db";
    
    // Opens a connection and hands it back to whoever asked
    public static Connection getConnection() {
        try{
            // Ask the driver to open database
            Connection conn = DriverManager.getConnection(URL);

            // Turn on foreign key checking for the connection
            try(Statement stmt = conn.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON");
            }
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Builds the tables use void to return nothing
    public static void createTables () {

        String sql = "CREATE TABLE IF NOT EXISTS Users (" +
            "user_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "username TEXT NOT NULL UNIQUE, " +  // No duplicate usernames
            "password_hash TEXT NOT NULL, " + 
            "salt TEXT NOT NULL, " +  // Stored as text (hashed in Java)
            "role TEXT NOT NULL" +  // "child" or "parent"
            ");";
        
        try (Connection conn = getConnection(); 
            Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("Users table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        String parentchild = "CREATE TABLE IF NOT EXISTS ParentChild (" +
            "parent_id INTEGER NOT NULL, " +
            "child_id INTEGER NOT NULL, " +
            "FOREIGN KEY (parent_id) REFERENCES Users(user_id), " +
            "FOREIGN KEY (child_id) REFERENCES Users(user_id)" +
            ");";

        try (Connection conn = getConnection(); 
            Statement stmt = conn.createStatement()) {
                stmt.execute(parentchild);
                System.out.println("ParentChild table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        String moods = "CREATE TABLE IF NOT EXISTS MoodEntries (" +
            "mood_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "child_id INTEGER NOT NULL, " +
            "mood_value INTEGER NOT NULL, " +
            "created_at TEXT NOT NULL, " +
            "FOREIGN KEY (child_id) REFERENCES Users(user_id)" +
            ");";

        try (Connection conn = getConnection();
            Statement stmt = conn.createStatement()) {
                stmt.execute(moods);
                System.out.println("MoodEntries table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        String journalentries = "CREATE TABLE IF NOT EXISTS JournalEntries (" +
            "journal_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "child_id INTEGER NOT NULL, " +
            "entry_text TEXT NOT NULL, " +
            "created_at TEXT NOT NULL, " +
            "FOREIGN KEY (child_id) REFERENCES Users(user_id)" +
            ");";

        try (Connection conn = getConnection(); 
            Statement stmt = conn.createStatement()) {
                stmt.execute(journalentries);
                System.out.println("JournalEntries table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        String comfortresponses = "CREATE TABLE IF NOT EXISTS ComfortResponses (" +
            "response_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "child_id INTEGER NOT NULL, " +
            "request_text TEXT NOT NULL, " +
            "response_text TEXT, " +
            "created_at TEXT NOT NULL, " +
            "FOREIGN KEY (child_id) REFERENCES Users(user_id)" +
            ");";

        try (Connection conn = getConnection(); 
            Statement stmt = conn.createStatement()) {
                stmt.execute(comfortresponses);
                System.out.println("ComfortResponses table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        String notifications = "CREATE TABLE IF NOT EXISTS Notifications (" +
            "notification_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "parent_id INTEGER NOT NULL, " +
            "child_id INTEGER NOT NULL, " +
            "message TEXT NOT NULL, " +
            "is_read INTEGER DEFAULT 0, " +
            "created_at TEXT NOT NULL, " +
            "FOREIGN KEY (parent_id) REFERENCES Users(user_id), " +
            "FOREIGN KEY (child_id) REFERENCES Users(user_id)" +
            ");";

        try (Connection conn = getConnection(); 
            Statement stmt = conn.createStatement()) {
                stmt.execute(notifications);
                System.out.println("Notifications table ready.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    public static void insertTestUser() {
        String sql = "INSERT INTO Users (username, password_hash, salt, role) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Test User 1 a parent
            pstmt.setString(1, "testparent");  //username
            pstmt.setString(2, "fakehash");    //password_hash
            pstmt.setString(3, "fakesalt");    //salt
            pstmt.setString(4, "parent");      //role
            pstmt.executeUpdate();

            // Test User 2 a child
            pstmt.setString(1, "testchild");
            pstmt.setString(2, "fakehash2");
            pstmt.setString(3, "fakesalt2");
            pstmt.setString(4, "child");
            pstmt.executeUpdate();

            System.out.println("Test user(s) added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read it back
    public static void printUsers() {
        String sql = "SELECT user_id, username, role FROM Users";

        try (Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            // rs.next() moves to the next row. It returns false when none are left
            while (rs.next()) {
                int id = rs.getInt("user_id");
                String name = rs.getString("username");
                String role = rs.getString("role");

                System.out.println(id + " | " + name + " | " + role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Temporary test: DELETE LATER
    public static void main(String[] args) {
        createTables();
        // insertTestUser(); //commented out to test DAO
        // UserDAO.createUser("testparent2", "fakehash", "fakesalt", "parent"); // Commented out, would print stack trace
        printUsers();

        // New Test
        // User u = UserDAO.findByUsername("testparent");
        // System.out.println( u != null ? u.getRole() : "not found");
        // System.out.println(UserDAO.findByUsername("nobody") == null);
        // System.out.println(UserDAO.findByUsername("testparent2") == null);

        // Testing MoodDAO
        // MoodDAO.saveMood(AppState.currentChildId, 2);
        // System.out.println(MoodDAO.getRecentMoods(AppState.currentChildId));
        // System.out.println(MoodDAO.getAverageMood(AppState.currentChildId));

        /* for (int score : MoodDAO.getRecentMoods(AppState.currentChildId)) {
            System.out.println(AppState.moodLabel(score));
        }
        */

        // JournalDAO.saveEntry(AppState.currentChildId, "Test Entry from the DAO"); // Commented out
        // ComfortDAO.saveRequest(AppState.currentChildId, "I could use a hug");
        // NotificationDAO.saveNotification(AppState.currentParentId, AppState.currentChildId, "I could use a hug");

        /* 
        for (String line : NotificationDAO.getNotifications(AppState.currentParentId)) {
            System.out.println(line);
        }
        */

        // Testing JournalDAO Commented out to test hashing 
        // System.out.println(JournalDAO.getEntryTexts(AppState.currentChildId));
        // System.out.println(JournalDAO.getLastEntryTime(AppState.currentChildId));
        // System.out.println();

        System.out.println();
        String salt = PasswordHasher.newSalt();
        String h = PasswordHasher.hash("secret123", salt);
        System.out.println(PasswordHasher.verify("secret123", salt, h));
        System.out.println(PasswordHasher.verify("wrong", salt, h));
    }
}
