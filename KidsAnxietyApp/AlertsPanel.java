import java.awt.Component;
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.*;

public class AlertsPanel extends BasePanel {
    public AlertsPanel (JFrame frame) {
        super();
        
        JLabel title = new JLabel("Alerts and Notifications");
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);

        JTextArea alertArea = new JTextArea();
        applyTextAreaSettings(alertArea);
        alertArea.setEditable(false); // read-only so parents cannot edit it

        // Try to read the notifications file
        try {
            BufferedReader reader = new BufferedReader(new FileReader("notifications.txt"));
            StringBuilder content = new StringBuilder();
            String line;
            while((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();
            alertArea.setText(content.toString());
        }
        catch (Exception ex) {
            alertArea.setText("No alerts yet!");
        }

        JScrollPane scrollPane = new JScrollPane(alertArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(400, 350));
        add(scrollPane);

        // Back button to return to parent home
        JButton backBtn = new JButton("Back");
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ParentHomePanel(frame));
            frame.revalidate();
        });
        add(backBtn);
    }
}
