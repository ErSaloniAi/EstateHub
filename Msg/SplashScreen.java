package Msg;

import javax.swing.*;
import java.awt.*;

public class SplashScreen {

    public static void pop() {

        // Create splash window
        JWindow splash = new JWindow();

        // Load image
        ImageIcon icon = new ImageIcon("C:\\Users\\Lenovo\\IdeaProjects\\Project_sem2\\estatehub.png");  // your image here

        // Add image
        JLabel label = new JLabel(icon);
        splash.getContentPane().add(label);

        // Set splash size same as image
        splash.setSize(icon.getIconWidth(), icon.getIconHeight());

        // Center it
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        splash.setLocation(
                (screen.width - splash.getWidth()) / 2,
                (screen.height - splash.getHeight()) / 2
        );

        // Show splash
        splash.setVisible(true);

        // Display for 3 seconds
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Close splash
        splash.dispose();

        // Open main window
        JFrame mainFrame = new JFrame("EstateHub App");
        mainFrame.setSize(600, 400);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SplashScreen.pop();
    }
}
