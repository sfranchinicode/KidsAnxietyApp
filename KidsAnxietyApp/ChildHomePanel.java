import javax.swing.*;

/* Runs when we do 'new ChildHomePanel(frame)'
Pass the JFrame so panels can trigger screen switches
 */
public class ChildHomePanel extends BasePanel{
    
    public ChildHomePanel(JFrame frame) {
        super();
        
        JLabel label = new JLabel("Hi there! What would you like to do?");
        add(label);

        // Button 1 - navigate to mood check-in screen
        JButton btn1 = new JButton("How are you feeling today?"); 
        btn1.addActionListener(e -> {  // e is the event here
            frame.getContentPane().removeAll(); // remove/wipe the current screen
            frame.add(new MoodPanel(frame)); // load mood screen
            frame.revalidate();  // repaint the window
        });
        
        add(btn1);
        

        // Button 2 - navigate to journal screen
        JButton btn2 = new JButton("Write in my Journal");
        btn2.addActionListener(e ->{
            frame.getContentPane().removeAll();
            frame.add(new JournalPanel(frame));
            frame.revalidate();
        });

        add(btn2);

        // Button 3 - navigate to the comfort/help screen
        JButton btn3 = new JButton("I need help!");
        btn3.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ComfortPanel(frame));
            frame.revalidate();
        });

        add(btn3);

        // Button 4 - Placeholder for calming activities
        JButton btn4 = new JButton("Do a calming activity (Coming Soon).");
        btn4.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Coming Soon!");
        });

        add(btn4);
    }
}
