import javax.swing.*;
import java.awt.*;

public class ViewRidesPage extends JFrame {
    public ViewRidesPage() {
        setTitle("View Rides");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea ridesArea = new JTextArea();
        ridesArea.setEditable(false);
        StringBuilder sb = new StringBuilder();
        if (HomePage.rides.isEmpty()) {
            sb.append("No rides available.");
        } else {
            for (int i = 0; i < HomePage.rides.size(); i++) {
                sb.append((i+1) + ". " + HomePage.rides.get(i) + "\n");
            }
        }
        ridesArea.setText(sb.toString());

        JScrollPane scrollPane = new JScrollPane(ridesArea);
        add(scrollPane);
        setVisible(true);
    }
}