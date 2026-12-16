import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;


public class LoginPanel extends BasePanel {
    public LoginPanel(JFrame frame) {
        super();
        frame.setJMenuBar(null);  // No menu needed on login screen

        add(Box.createVerticalGlue());

        JLabel title = new JLabel("Welcome! Please log in.");
        title.setFont(new Font("Times New Roman", Font.BOLD, 25));
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);
        add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        usernameLabel.setAlignmentX(CENTER_ALIGNMENT);
        add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(250, 30));
        usernameField.setAlignmentX(CENTER_ALIGNMENT);
        add(usernameField);
        add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));
        passwordLabel.setAlignmentX(CENTER_ALIGNMENT);
        add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(250, 30));
        passwordField.setAlignmentX(CENTER_ALIGNMENT);
        add(passwordField);
        add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel errorLabel = new JLabel(" ");  // Empty till a login fail
        errorLabel.setAlignmentX(CENTER_ALIGNMENT);
        add(errorLabel);

        JButton loginBtn = new JButton("Log In");
        loginBtn.setAlignmentX(CENTER_ALIGNMENT);
        loginBtn.addActionListener(e -> {
            // Get password
            String password = new String(passwordField.getPassword());
            User user = AuthenticationService.authenticate(usernameField.getText(), password);

            if (user == null) {
                errorLabel.setText("Invalid username or password.");
                passwordField.setText("");
                return;
            }

            SessionManager.login(user);

            if (user.getRole().equals("child")) {
                AppState.currentChildId = user.getUserId();
                frame.getContentPane().removeAll();
                frame.add(new ChildHomePanel(frame));
                frame.revalidate();
            } else {
                AppState.currentParentId = user.getUserId();
                frame.getContentPane().removeAll();
                frame.add(new ParentHomePanel(frame));
                frame.revalidate();
            }
        });
        add(loginBtn);

        add(Box.createVerticalGlue());
    }
}
