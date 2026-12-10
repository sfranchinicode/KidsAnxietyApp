
import javax.swing.JFrame;
import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {

        // Create new tables before the UI opens
        DatabaseManager.createTables(); 
        
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kids Anxiety App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400,600);
            frame.setLocationRelativeTo(null); // Center window on the screen

            LaunchPanel launchPanel = new LaunchPanel(frame);
            frame.add(launchPanel);

            frame.setVisible(true);
        });
    }
    
}
