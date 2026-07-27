import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {

        setTitle("Typing Speed Test - Login");

        setSize(500,400 );
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10 , 10));


        JLabel title = new JLabel("Welcome to Typing Speed Test", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        // Components
        panel.add(new JLabel("Username:"));
        userField = new JTextField();
        panel.add(userField);


        panel.add(new JLabel("Password:"));
        passField = new JPasswordField();
        panel.add(passField);

        panel.add(new JLabel(""));

        add(panel, BorderLayout.CENTER);

        // Button panel
        JPanel bPanel = new JPanel(new GridLayout(4, 1, 10, 8));
        bPanel.setBorder(BorderFactory.createEmptyBorder(0, 80, 15, 80));


        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton exitBtn = new JButton("Exit");

        loginBtn.setFont(new Font("Arial", Font.BOLD, 12));

        bPanel.add(loginBtn);
        bPanel.add(registerBtn);
        bPanel.add(exitBtn);

        add(bPanel , BorderLayout.SOUTH);

        UserAuth auth = new UserAuth();
        // Button actions
        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (auth.login(username, password)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                new MenuFrame(username);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Login Failed!");
            }
        });

        registerBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.trim().isEmpty() || password.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Username and password cannot be empty!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(auth.register(username, password)) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
            } else {
                JOptionPane.showMessageDialog(this, "User already exists!");
            }
        });


        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
