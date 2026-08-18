import java.awt.Font;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;


public class ComfortPanel extends BasePanel {
    public ComfortPanel(JFrame frame) {

        setMenu(frame, "child");
        add(Box.createVerticalGlue());

        JLabel needsLabel = new JLabel("What do you feel like you need right now?");
        needsLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        needsLabel.setAlignmentX(CENTER_ALIGNMENT);
        add(needsLabel);

        add(Box.createRigidArea(new java.awt.Dimension(0,20)));

        List<String> needsList = new ArrayList<>();
        needsList.add("I could use a hug.");
        needsList.add("I just need to cry.");
        needsList.add("I want to talk");
        needsList.add("I want to be left alone.");
        needsList.add("I don't know what I need right now.");

        for (String option : needsList) {
            
            JButton btn = new JButton(option);
            btn.setAlignmentX(CENTER_ALIGNMENT);
            btn.addActionListener (e -> {
                try {
                    String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                    // Write to comfort_response.txt
                    BufferedWriter w1 = new BufferedWriter(new FileWriter("comfort_responses.txt", true));
                    w1.write("Time: " + now); 
                    w1.newLine(); 
                    w1.write("Choice: " + option);
                    w1.newLine();
                    w1.write("---");
                    w1.newLine();
                    w1.close();

                    // Write a notifications.txt (Parent alert)
                    BufferedWriter w2 = new BufferedWriter(new FileWriter("notifications.txt", true));
                    w2.write("Time: " + now);
                    w2.newLine();
                    w2.write("Choice: " + option); 
                    w2.newLine();
                    w2.write("---");
                    w2.newLine();
                    w2.close();

                    // Confirmation popup - no new screen needed
                    JOptionPane.showMessageDialog(frame, "Thank you for sharing. You're not alone.");

                    // Navigate home after they close the popup
                    frame.getContentPane().removeAll();
                    frame.add(new ChildHomePanel(frame));
                    frame.revalidate();
                } 
                catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
            add(btn);
            add(Box.createRigidArea(new java.awt.Dimension(0, 10))); 
        }     
        add(Box.createVerticalGlue()); 
    }
}
