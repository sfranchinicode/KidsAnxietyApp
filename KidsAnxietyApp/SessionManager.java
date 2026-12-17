public class SessionManager {
    // The logged in user or null if nobody is logged in
    private static User currentUser = null;

    public static void login(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    // Make currentUser empty again
    public static void clear() {
        currentUser = null;
    }

    // Check isLoggedIn() first so a null user cant crash the method
    public static boolean isParent() {
        return isLoggedIn() && currentUser.getRole().equals("parent");
    }
} 