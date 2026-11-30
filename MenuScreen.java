import javax.swing.*;
import java.awt.*;
import java.io.File;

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

        //Main welcome panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        //Application title
        JLabel titleLabel = new JLabel("Recursion Explanator");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Welcome message
        JLabel welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Application description
        JLabel descriptionLabel = new JLabel(
            "Help better understand and visualize recursive programs"
        );

        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        //New Project button
        JButton newProjectButton = new JButton("New Project");

        newProjectButton.setFont(new Font("Arial", Font.PLAIN, 16));
        newProjectButton.setPreferredSize(new Dimension(220, 45));
        newProjectButton.setMaximumSize(new Dimension(220, 45));
        newProjectButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Open the main GUI with a blank workspace
        newProjectButton.addActionListener(e -> {
            RecursionGUI gui = new RecursionGUI();
            gui.setVisible(true);

            //close the menu screen
            dispose();
        });
        
        //Open Existing File button
        JButton openFileButton = new JButton("Open Existing File");

        openFileButton.setFont(new Font("Arial", Font.PLAIN, 16));
        openFileButton.setPreferredSize(new Dimension(220, 45));
        openFileButton.setMaximumSize(new Dimension(220, 45));
        openFileButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Open an existing Java file
        openFileButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();

            fileChooser.setFileFilter(
                new javax.swing.filechooser.FileNameExtensionFilter(
                    "Java Source Files (*.java)",
                    "java"
                )
            );

            int result = fileChooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();

                RecursionGUI gui = new RecursionGUI();

                gui.loadJavaFile(selectedFile);
                gui.setVisible(true);

                //Close the menu screen
                dispose();
            }
        });

        //Exit button
        JButton exitButton = new JButton("Exit");

        exitButton.setFont(new Font("Arial", Font.PLAIN, 16));
        exitButton.setPreferredSize(new Dimension(220, 45));
        exitButton.setMaximumSize(new Dimension(220, 45));
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        exitButton.addActionListener(e -> System.exit(0));

        //Add compoents to the panel
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(welcomeLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(descriptionLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(newProjectButton);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(openFileButton);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(exitButton);
        mainPanel.add(Box.createVerticalGlue());

        //Add panel to the window
        add(mainPanel, BorderLayout.CENTER);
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