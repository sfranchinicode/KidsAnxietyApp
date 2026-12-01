import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    
    // jdbc:sqlite is saying use the SQLite driver
    private static final String URL = "jdbc:sqlite:kidsapp.db";
    
    // Opens a connection and hands it back to whoever asked
    public static Connection getConnection() {
        try{
            // Ask the driver to open database
            Connection conn = DriverManager.getConnection(URL);
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Temporary test: DELETE LATER
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connected to database!");
        }
    }
}
