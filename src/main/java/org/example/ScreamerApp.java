package org.example;

import javax.swing.*;
import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class ScreamerApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createGUI());
    }

    private static void createGUI() {
        JFrame frame = new JFrame("Screamer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fullscreen
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 20, 20));

        JButton scareButton = new JButton("SCREAM");
        scareButton.setFont(new Font("Arial", Font.BOLD, 30));

        scareButton.addActionListener(e -> triggerScreamer(frame));

        JButton exitButton = new JButton("EXIT");
        exitButton.setFont(new Font("Arial", Font.BOLD, 30));
        exitButton.addActionListener(e -> System.exit(0));

        panel.add(scareButton);
        panel.add(exitButton);

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void triggerScreamer(JFrame frame) {
        // Show image
        JLabel imageLabel = new JLabel(new ImageIcon("screamer.jpg"));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JWindow scareWindow = new JWindow(frame);
        scareWindow.getContentPane().add(imageLabel);
        scareWindow.setBounds(GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getMaximumWindowBounds());

        scareWindow.setVisible(true);

        // Play sound
        playSound("scream.wav");

        // Auto close after 3 seconds
        Timer timer = new Timer(3000, e -> scareWindow.dispose());
        timer.setRepeats(false);
        timer.start();
    }

    private static void playSound(String soundFile) {
        try {
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(new File(soundFile));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInput);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}