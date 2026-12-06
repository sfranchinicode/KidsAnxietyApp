// A plain data holder

public class User {
    private int userId;
    private String username;
    private String passwordHash;
    private String salt;
    private String role;

    // Constructor fills in all five fields at once
    public User(int userId, String username, String passwordHash, String salt, String role) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
        this. role = role;
    }

    // Getters so other classes can read the fields
    public int getUserId() {return userId;}
    public String getUsername() {return username;}
    public String getPasswordHash() {return passwordHash;}
    public String getSalt() {return salt;}
    public String getRole() {return role;} 
}
