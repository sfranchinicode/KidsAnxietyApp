import javax.swing.*;

public class LaunchPanel extends BasePanel{
    public LaunchPanel(JFrame frame) {
        super();

        JLabel label = new JLabel("Are you a child or a parent?");
        add(label);

        // Button for child
        JButton btn1 = new JButton("Child");
        btn1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ChildHomePanel(frame));
            frame.revalidate();
        });

        add(btn1);

        // Button for parent
        JButton btn2 = new JButton("Parent");
        btn2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ParentHomePanel(frame));
            frame.revalidate();
        });

        add(btn2);
        
    }
}
