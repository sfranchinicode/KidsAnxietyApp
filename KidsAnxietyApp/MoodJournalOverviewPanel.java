import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import javax.swing.*;

public class MoodJournalOverviewPanel extends BasePanel {
    public MoodJournalOverviewPanel(JFrame frame) {
        super();

        setMenu(frame, "Parent");
        setBackground(new Color(255, 255, 204));
        add(Box.createVerticalGlue()); // Push content down

        JLabel title = new JLabel("Mood & Journal Overview");
        title.setFont(new Font("Times New Roman", Font.BOLD, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);

        add(Box.createRigidArea(new java.awt.Dimension(0,20)));

        // Last 5 moods from the database, turned back into labels
        ArrayList<String> recentMoods = new ArrayList<>();
        for (int score : MoodDAO.getRecentMoods(AppState.currentChildId)){
            recentMoods.add(AppState.moodLabel(score));
            }
        double avgMood = MoodDAO.getAverageMood(AppState.currentChildId);


        // Read Journal Entries from journal_entries.txt
        ArrayList<Integer> wordCounts = new ArrayList<>();
        String lastEntryTime = null;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("journal_entries.txt"));
            StringBuilder fullText = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                fullText.append(line).append("\n");
            }
            reader.close();

            String[] entries = fullText.toString().split("---");
            for (String entry : entries) {
                String[] lines = entry.trim().split("\n");
                if (lines.length < 3) continue; // skip incomplete entries
                String dateLine = lines[0];
                String entryLine = lines[2]; 
                int wordCount = entryLine.replace("Entry: ", "").trim().split("\\s+").length;
                wordCounts.add(wordCount);
                lastEntryTime = dateLine.replace("Date: ", "").trim();
            }
        }
        catch (Exception ex) {
            // File does not exist yet
        }

        double avgWords = 0;
        if (!wordCounts.isEmpty()) {
            int total = 0;
            for (int w : wordCounts) total += w;
            avgWords = (double) total / wordCounts.size();
        }

        // Build Display Text
        StringBuilder info = new StringBuilder();
        info.append("Recent moods: ");
        info.append(recentMoods.isEmpty() ? "None" : String.join(", ", recentMoods));
        info.append("\n\n");
        info.append(String.format("Average mood (0-5): %.2f\n\n", avgMood));
        info.append(String.format("Average journal entry length: %.1f", avgWords));
        info.append(" words\n\n");
        info.append("Last journal entry time: ");
        info.append(lastEntryTime != null ? lastEntryTime : "None");

        JTextArea infoArea = new JTextArea(info.toString());
        applyTextAreaSettings(infoArea);
        infoArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(infoArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(400, 300));
        add(scrollPane);

        add(Box.createRigidArea(new java.awt.Dimension(0,10)));

        JButton backBtn = new JButton("Back");
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new ParentHomePanel(frame));
            frame.revalidate();
        });
        add(backBtn);

        add(Box.createVerticalGlue()); // Push content up
    }
}
