import javax.swing.*;

public class ParentHomePanel extends BasePanel {
    public ParentHomePanel(JFrame frame) {
        super();

        JLabel label = new JLabel("Hi there! What would you like to do?");
        add(label);

        // Button 1 - Mood and journal overview
        JButton btn1 = new JButton("Child(ren) mood and journal overview.");
        btn1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new MoodJournalOverviewPanel(frame));
            frame.revalidate();
        });
        add(btn1);

        // Button 2 - Alerts and Notifications

        // Button 3- Guidance and tips (placeholder)
        JButton btn3 = new JButton("Guidance and Tips");
        btn3.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });
        add(btn3);

        // Button 4 - Activity and progress tracking (placeholder)

        // Button 5 - Emergency Contact setup (placeholder)

        // Button 6 - Therapist Collaberation (placeholder)

        // Button 7 - Add a child (placeholder)
    }
}
