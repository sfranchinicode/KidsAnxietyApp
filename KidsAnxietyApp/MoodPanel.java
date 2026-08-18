import java.awt.Font;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

public class MoodPanel extends BasePanel{
    public MoodPanel(JFrame frame) {

        setMenu(frame, "child");
        add(Box.createVerticalGlue()); // Push content down

        JLabel label = new JLabel("What mood fits you best?");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setAlignmentX(CENTER_ALIGNMENT);
        add(label);

        add(Box.createRigidArea(new java.awt.Dimension(0, 20)));

        // Use Map Entry to keep mood scores with the appropriate mood
        LinkedHashMap<String, Integer> moodScores = new LinkedHashMap<>();
        moodScores.put("😃 Happy", 5);
        moodScores.put("😕 Okay", 4);
        moodScores.put("😟 Worried", 3);
        moodScores.put("😰 Scared", 2);
        moodScores.put("😢 Sad", 1);
        moodScores.put("😡 Angry", 0);

        // A loop to create a JButton per mood
        for (Map.Entry<String, Integer> entry : moodScores.entrySet()) {
            String mood = entry.getKey();
            int score = entry.getValue();

            JButton btn = new JButton(mood);
            btn.setAlignmentX(CENTER_ALIGNMENT);
            btn.addActionListener(e -> {
                AppState.selectedMood = mood;
                AppState.selectedScore = score;
                try {
                    // Write to mood_log.txt
                    BufferedWriter writer = new BufferedWriter(new FileWriter("mood_log.txt", true));
                    String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    writer.write("Mood: " + mood);
                    writer.newLine();
                    writer.close();
                }
                catch (Exception ex) {
                    ex.printStackTrace();
                }
                frame.getContentPane().removeAll();
                frame.add(new JournalPanel(frame));
                frame.revalidate();
            });
            add(btn);

            add(Box.createRigidArea(new java.awt.Dimension(0, 10)));
        }

        add(Box.createVerticalGlue());
    }  
}
