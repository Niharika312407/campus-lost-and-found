import javax.swing.*;
import java.awt.*;

public class FeedPanel extends JFrame {

    public FeedPanel() {
        setTitle("Student Feed Panel (Under Development)");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Feed - Under Development", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JTextArea info = new JTextArea();
        info.setText("This panel will display:\n\n"
                + "- List of lost items\n"
                + "- List of found items\n"
                + "- Search functionality\n\n"
                + "Data will be fetched from database in next phase.");
        info.setEditable(false);

        add(title, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new FeedPanel();
    }
}