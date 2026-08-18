import java.awt.Font;
import javax.swing.*;

public class LaunchPanel extends BasePanel{
    public LaunchPanel(JFrame frame) {
        super();

        add(Box.createVerticalGlue()); // Push content down from top

        JLabel label = new JLabel("Are you a child or a parent?");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setAlignmentX(CENTER_ALIGNMENT);
        add(label);

        add(Box.createRigidArea(new java.awt.Dimension(0,20)));

        // Button for child
        JButton btn1 = new JButton("   Child   ");
        btn1.setAlignmentX(CENTER_ALIGNMENT);
        btn1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ChildHomePanel(frame));
            frame.revalidate();
        });
        add(btn1);

        add(Box.createRigidArea(new java.awt.Dimension(0, 10)));

        // Button for parent
        JButton btn2 = new JButton("  Parent  ");
        btn2.setAlignmentX(CENTER_ALIGNMENT);
        btn2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ParentHomePanel(frame));
            frame.revalidate();
        });
        add(btn2);

        add(Box.createVerticalGlue()); // Push content up
        
    }
}
