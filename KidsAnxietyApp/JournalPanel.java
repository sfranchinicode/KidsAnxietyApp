import java.awt.Component;
import java.awt.Dimension;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;


public class JournalPanel extends BasePanel {
    
    public JournalPanel(JFrame frame) {
        super(); 

        setMenu(frame, "child");

        // Mood label using AppState
        JLabel moodLabel = new JLabel("You're feeling: " + AppState.selectedMood);
        moodLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(moodLabel);

        // Create text area and button
        JTextArea textArea = new JTextArea(10, 30);
        applyTextAreaSettings(textArea);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT); 
        scrollPane.setMaximumSize(new Dimension(300, 500)); // FIXME adjust padding to be automatic on the screen. IE if maximized it auto adjusts
        add(scrollPane);
        JButton saveBtn = new JButton("Save");
        saveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        saveBtn.setEnabled(false);
        add(saveBtn);

        // Listen for text changes to enable/disable save button
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {checkText();} // text added
            public void removeUpdate(DocumentEvent e) {checkText();} // text deleted
            public void changedUpdate(DocumentEvent e) {checkText();} // text styled

            private void checkText() { 
                saveBtn.setEnabled(! textArea.getText().trim().isEmpty());
            }
        });

        // Save button - write to file then navigate home
        saveBtn.addActionListener(e -> {
                if (JournalDAO.saveEntry(AppState.currentChildId, textArea.getText())) {

                    // Reset shared state after saving
                    AppState.selectedMood = "";
                    AppState.selectedScore = 0;

                    //Navigate back to home screen
                    frame.getContentPane().removeAll();
                    frame.add(new ChildHomePanel(frame));
                    frame.revalidate();
                
            } else {
                // Stay on this screen so the entry isnt lost
                JOptionPane.showMessageDialog(frame, "Could not save your entry. Please try again");
            }
        });
    }
}
