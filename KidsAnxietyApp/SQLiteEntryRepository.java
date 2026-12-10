import java.util.ArrayList;

public class SQLiteEntryRepository implements DataRepository {
    @Override
    public boolean saveMood(int childId, int moodValue) {
        return MoodDAO.saveMood(childId, moodValue);
    }

    @Override
    public boolean saveJournalEntry(int childId, String entryText) {
        return JournalDAO.saveEntry(childId, entryText);
    }

    @Override
    public boolean saveComfortRequest(int childId, String requestText) {
        return ComfortDAO.saveRequest(childId, requestText);
    }

    @Override
    public boolean saveNotification(int parentId, int childId, String message) {
        return NotificationDAO.saveNotification(parentId, childId, message);
    }

    @Override
    public ArrayList<Integer> getRecentMoods(int childId) {
        return MoodDAO.getRecentMoods(childId);
    }
    @Override
    public double getAverageMood(int childId) {
        return MoodDAO.getAverageMood(childId);
    }

    @Override
    public ArrayList<String> getJournalEntries(int childId) {
        return JournalDAO.getEntryTexts(childId);
    }

    @Override
    public String getLastJournalTime(int childId) {
        return JournalDAO.getLastEntryTime(childId);
    }

    @Override
    public ArrayList<String> getNotifications(int parentId) {
        return NotificationDAO.getNotifications(parentId);
    }
}
