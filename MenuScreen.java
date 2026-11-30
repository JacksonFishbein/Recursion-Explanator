import javax.swing.*;
import java.awt.*;

public class MenuScreen extends JFrame {

    //Menu Screen dimensions
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 550;

    public MenuScreen() {

        //Configuration for the welcom window
        setTitle("Recursion Explanator");
        setSize(WINDOW_WIDTH,WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //Main windown layout
        setLayout(new BorderLayout());

        //Application title
        JLabel titleLabel = new JLabel(
            "Recursion Explanator",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));

        //Add title to window
        add(titleLabel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            //Use Windows System appearance
            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.out.println("Could not load system look and feel");
            }

            MenuScreen menuScreen = new MenuScreen();
            menuScreen.setVisible(true);
        });
    }
}