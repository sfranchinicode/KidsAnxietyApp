// Scratch main that will be deleted. Use this to test and break things and debug

public class ScratchMain {
    // Creates one account with a properly hashed password
    static void seed(String username, String password, String role) {
        String salt = PasswordHasher.newSalt();
        String hash = PasswordHasher.hash(password, salt);
        UserDAO.createUser(username, hash, salt, role);
    }

    public static void main(String[] args) {
        DatabaseManager.createTables();
        // seed("parent1", "parentpass1", "parent");
        // seed("child1", "childpass1", "child");

        System.out.println(AuthenticationService.authenticate("parent1", "parentpass1") != null);  // True
        System.out.println(AuthenticationService.authenticate("parent1", "wrong") != null);        // False
        System.out.println(AuthenticationService.authenticate("nobody", "x") != null);             // False
        System.out.println(AuthenticationService.authenticate("", "") != null);                    // False
    }
}
