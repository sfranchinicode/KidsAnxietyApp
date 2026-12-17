import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class AlertsPanel extends BasePanel {
    public AlertsPanel (JFrame frame) {
        super();
        if (denyUnlessParent(frame)) return;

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

        // Ask database for this parent's alerts 
        ArrayList<String> alerts = NotificationDAO.getNotifications(AppState.currentParentId);

        if (alerts.isEmpty()) {
            alertArea.setText("No alerts yet!");
        } else {
            alertArea.setText(String.join("\n\n", alerts));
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
