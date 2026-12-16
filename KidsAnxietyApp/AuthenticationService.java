public class AuthenticationService {
    public static User authenticate(String username, String password) {

        // Fault tolerance: blank fields fail immediately
        if (username == null || username.trim().isEmpty() 
            || password == null || password.isEmpty()) {
            
            return null;
        }

        User user = UserDAO.findByUsername(username.trim());

        if (user == null) return null;

        if (PasswordHasher.verify(password, user.getSalt(), user.getPasswordHash())) {
            return user;
        } else {
            return null;
        }
    }
}
