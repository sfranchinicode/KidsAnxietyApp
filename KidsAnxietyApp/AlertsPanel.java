import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.*;

public class AlertsPanel extends BasePanel {
    public AlertsPanel (JFrame frame) {
        super();

        setMenu(frame, "Parent");
        setBackground(new Color(0, 153, 76));
        
        JLabel title = new JLabel("Alerts and Notifications");
        title.setFont(new Font("Times New Roman", Font.BOLD, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);

        add(Box.createRigidArea(new java.awt.Dimension(0,20)));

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

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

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
