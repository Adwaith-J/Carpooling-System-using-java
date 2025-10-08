import javax.swing.*;
import java.awt.*;

public class AddRidePage extends JFrame {
    public AddRidePage(String username) {
        setTitle("Add Ride - " + username);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));
        JLabel destLabel = new JLabel("Destination:");
        JTextField destField = new JTextField();

        JLabel dateLabel = new JLabel("Date (DD-MM-YYYY):");
        JTextField dateField = new JTextField();

        JLabel seatsLabel = new JLabel("Seats Available:");
        JTextField seatsField = new JTextField();

        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");
        add(destLabel); add(destField);
        add(dateLabel); add(dateField);
        add(seatsLabel); add(seatsField);
        add(submitButton); add(cancelButton);
        submitButton.addActionListener(e -> {
            String destination = destField.getText();
            String date = dateField.getText();
            String seats = seatsField.getText();
            if (destination.isEmpty() || date.isEmpty() || seats.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            } else {
                String ride = "Destination: " + destination + ", Date: " + date + ", Seats: " + seats;
                HomePage.rides.add(ride);
                JOptionPane.showMessageDialog(this, "Ride added:\n" + ride);
                dispose();
            }
        });

        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}