import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

public class MoodPanel extends BasePanel{
    public MoodPanel(JFrame frame) {

        JLabel label = new JLabel("What mood fits you best?");
        add(label);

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
            btn.addActionListener(e -> {
                AppState.selectedMood = mood;
                AppState.selectedScore = score;
                frame.getContentPane().removeAll();
                frame.add(new JournalPanel(frame));
                frame.revalidate();
            });
            add(btn);
        }
    }  
}
