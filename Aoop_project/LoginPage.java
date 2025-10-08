import javax.swing.*;
import java.awt.event.*;

public class LoginPage extends JFrame {
    JTextField userText;
    JPasswordField passText;

    public LoginPage() {
        setTitle("User Login");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 30, 100, 25);
        add(userLabel);

        userText = new JTextField();
        userText.setBounds(150, 30, 150, 25);
        add(userText);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 70, 100, 25);
        add(passLabel);

        passText = new JPasswordField();
        passText.setBounds(150, 70, 150, 25);
        add(passText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 110, 100, 25);
        add(loginButton);

        loginButton.addActionListener(e -> {
            String username = userText.getText();
            String password = String.valueOf(passText.getPassword());

            if (username.equals("admin") && password.equals("1234")) {
                dispose();
                new HomePage(username);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}