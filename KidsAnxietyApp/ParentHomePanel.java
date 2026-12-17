import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class ParentHomePanel extends BasePanel {
    public ParentHomePanel(JFrame frame) {
        super();
        if (denyUnlessParent(frame)) return;
        
        setMenu(frame, "parent");

        setBackground(new Color(255, 255, 204)); // Pick a cooling color for calmness
        add(Box.createVerticalGlue()); // Push content down

        JLabel label = new JLabel("Hi there! What would you like to do?");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setAlignmentX(CENTER_ALIGNMENT);
        add(label);

        add(Box.createRigidArea(new java.awt.Dimension(0, 20)));

        // Button 1 - Mood and journal overview
        JButton btn1 = new JButton("Child(ren) mood and journal overview.");
        btn1.setAlignmentX(CENTER_ALIGNMENT);
        btn1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new MoodJournalOverviewPanel(frame));
            frame.revalidate();
        });
        add(btn1);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 2 - Alerts and Notifications
        JButton btn2 = new JButton("Alerts and Notifications");
        btn2.setAlignmentX(CENTER_ALIGNMENT);
        btn2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new AlertsPanel(frame));
            frame.revalidate();
        });
        add(btn2);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 3- Guidance and tips (placeholder)
        JButton btn3 = new JButton("Guidance and Tips");
        btn3.setAlignmentX(CENTER_ALIGNMENT);
        btn3.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn3);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 4 - Activity and progress tracking (placeholder)
        JButton btn4 = new JButton("Activity and Progress");
        btn4.setAlignmentX(CENTER_ALIGNMENT);
        btn4.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn4);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 5 - Emergency Contact setup (placeholder)
        JButton btn5 = new JButton("Emergency Contact Setup");
        btn5.setAlignmentX(CENTER_ALIGNMENT);
        btn5.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn5);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 6 - Therapist Collaboration (placeholder)
        JButton btn6 = new JButton("Therapist Collaberation");
        btn6.setAlignmentX(CENTER_ALIGNMENT);
        btn6.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn6);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        // Button 7 - Add a child (placeholder)
        JButton btn7 = new JButton("Add a Child");
        btn7.setAlignmentX(CENTER_ALIGNMENT);
        btn7.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn7);

        add(Box.createVerticalGlue()); // Push content up
    }
}
