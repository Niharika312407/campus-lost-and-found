import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JFrame {

    public AdminPanel() {
        setTitle("Admin Panel (Under Development)");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Admin Panel - Under Development", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JTextArea info = new JTextArea();
        info.setText("This panel will allow admin to:\n\n"
                + "- View all reported items\n"
                + "- Manage records\n"
                + "- Delete or update entries\n\n"
                + "Feature will be implemented in next phase.");
        info.setEditable(false);

        add(title, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new AdminPanel();
    }
}