import java.util.ArrayList;

public interface DataRepository {
    boolean saveMood(int childId, int moodValue);
    ArrayList<Integer> getRecentMoods(int childId);
    double getAverageMood(int childId);

    boolean saveJournalEntry(int childId, String entryText);
    ArrayList<String> getJournalEntries(int childId);
    String getLastJournalTime(int childId);

    boolean saveComfortRequest(int childId, String requestText);

    boolean saveNotification(int parentId, int childId, String message);
    ArrayList<String> getNotifications(int parentId);
}
