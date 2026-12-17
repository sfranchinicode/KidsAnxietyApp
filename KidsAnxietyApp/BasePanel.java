import java.awt.Color;
import javax.swing.*;

/*
The purpose of this class is to set a standard background and format for
all the panels. If a panel needs to be adjusted for a specific purpose 
or design it can be performed in the panel itself.
 */

public class BasePanel extends JPanel {
    public BasePanel() {
        setBackground(new Color(153, 255, 255));
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    // Returns true and sends user to login screen if current user is NOT a parent
    protected boolean denyUnlessParent(JFrame frame) {
        if (SessionManager.isParent()) {
            return false;
        }
        frame.getContentPane().removeAll();
        frame.add(new LoginPanel(frame));
        frame.revalidate();
        return true;  // denied
    }

    protected void applyTextAreaSettings(JTextArea area) {
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
    }

    protected void setMenu(JFrame frame, String role) {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu(role.equals("child") ? "Menu" : "Parent Menu");

        if (role.equals("child")) {
            JMenuItem moodItem = new JMenuItem("Mood Check In");
            moodItem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(new MoodPanel(frame));
                frame.revalidate();
            });

            JMenuItem journalItem = new JMenuItem("Journal");
            journalItem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(new JournalPanel(frame));
                frame.revalidate();
            });

            JMenuItem helpItem = new JMenuItem("Help Needed");
            helpItem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(new ComfortPanel(frame));
                frame.revalidate();
            });

            JMenuItem calmItem = new JMenuItem("Calming Activities");
            calmItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon");
            });

            JMenuItem logOut = new JMenuItem("Log out");
            logOut.addActionListener(e -> {
                SessionManager.clear();
                frame.setContentPane(new LoginPanel(frame));
                frame.revalidate();
                frame.repaint();
            });

            menu.add(moodItem);
            menu.add(journalItem);
            menu.add(helpItem);
            menu.add(calmItem);
            menu.add(logOut);
        }

        else {
            JMenuItem overviewItem = new JMenuItem("Mood/Journal Overview");
            overviewItem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(new MoodJournalOverviewPanel(frame));
                frame.revalidate();
            });

            JMenuItem alertsItem = new JMenuItem("Alerts/Notifications");
            alertsItem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(new AlertsPanel(frame));
                frame.revalidate();
            });

            JMenuItem guidanceItem = new JMenuItem("Guidance & Tips");
            guidanceItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon!");
            });

            JMenuItem activityItem = new JMenuItem("Activity & Progress");
            activityItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon!");
            });

            JMenuItem emergencyItem = new JMenuItem("Emergency Contact(s)");
            emergencyItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon!");
            });

            JMenuItem therapistItem = new JMenuItem("Therapist Collaboration");
            therapistItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon!");
            });

            JMenuItem addChildItem = new JMenuItem("Add Child");
            addChildItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Coming Soon");
            });

            JMenuItem logOut = new JMenuItem("Log Out");
            logOut.addActionListener(e -> {
                SessionManager.clear();
                frame.setContentPane(new LoginPanel(frame));
                frame.revalidate();
                frame.repaint();
            });

            menu.add(overviewItem);
            menu.add(alertsItem);
            menu.add(guidanceItem);
            menu.add(activityItem);
            menu.add(emergencyItem);
            menu.add(therapistItem);
            menu.add(addChildItem);
            menu.add(logOut);
        }

        menuBar.add(menu);
        frame.setJMenuBar(menuBar);
        frame.revalidate();
    }
}
