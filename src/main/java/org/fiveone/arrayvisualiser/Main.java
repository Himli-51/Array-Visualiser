package org.fiveone.arrayvisualiser;

import javax.swing.*;
import java.awt.Dimension;

public class Main {
    private static final int FRAME_WIDTH = 1280;
    private static final int FRAME_HEIGHT = 640;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Array Visualiser");

        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setMinimumSize(new Dimension(800, 400));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Visualiser visualiser = new Visualiser(FRAME_WIDTH, FRAME_HEIGHT);
        frame.add(visualiser);
        frame.setVisible(true);
        frame.pack();

        EventHandler eventHandler = new EventHandler(visualiser);
        Timer timer = new Timer(EventHandler.EVENT_INTERVAL_MS, eventHandler);
        timer.start();
    }
}
