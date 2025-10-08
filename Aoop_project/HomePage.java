import javax.swing.*;
import java.util.ArrayList;

public class HomePage extends JFrame {
    // Shared ride list
    public static ArrayList<String> rides = new ArrayList<>();
    public HomePage(String username) {
        setTitle("Homepage - Welcome " + username);
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel welcomeLabel = new JLabel("Welcome, " + username + "!");
        welcomeLabel.setBounds(120, 30, 200, 25);
        add(welcomeLabel);

        JButton addRideButton = new JButton("Add Ride");
        addRideButton.setBounds(120, 70, 150, 30);
        add(addRideButton);

        JButton viewRidesButton = new JButton("View Rides");
        viewRidesButton.setBounds(120, 110, 150, 30);
        add(viewRidesButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(120, 150, 150, 30);
        add(logoutButton);

        addRideButton.addActionListener(e -> new AddRidePage(username));
        viewRidesButton.addActionListener(e -> new ViewRidesPage());
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginPage();
        });
        setVisible(true);
    }
}