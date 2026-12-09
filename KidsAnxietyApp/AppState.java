public class AppState {
    public static String selectedMood = "";
    public static int selectedScore = 0;

    // TEMPORARY: stand-in till login exists. 2 = "testchild" row in Users
    public static int currentChildId = 2;

    // Turn stored mood number back into label for display
    public static String moodLabel(int score) {
        switch (score) {
            case 5: return "😃 Happy";
            case 4: return "😕 Okay";
            case 3: return "😟 Worried";
            case 2: return "😰 Scared";
            case 1: return "😢 Sad";
            case 0: return "😡 Angry";
            default: return "Unknown";
        }
    }

    // TEMPORARY: stand-in till login exists. 
    public static int currentParentId = 2;
}

