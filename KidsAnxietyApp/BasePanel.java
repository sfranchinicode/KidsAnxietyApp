import java.awt.Color;
import javax.swing.*;

/*
The purpose of this class is to set a standard background and format for
all the panels. If a panel needs to be adjusted for a specific purpose 
or design it can be performed in the panel itself.
 */

public class BasePanel extends JPanel {
    public BasePanel() {
        setBackground(Color.CYAN);
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
    protected void applyTextAreaSettings(JTextArea area) {
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
    }
}
