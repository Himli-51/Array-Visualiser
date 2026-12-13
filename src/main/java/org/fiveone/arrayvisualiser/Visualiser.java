package org.fiveone.arrayvisualiser;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame;
import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

import javax.swing.*;
import java.awt.*;

public class Visualiser extends JPanel {
    private AlgorithmFrame frame;
    private String sortName;
    private int stepTotal;

    private int panelWidth;
    private int panelHeight;

    public Visualiser(int width, int height) {
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(width, height));
    }

    private void drawArray(Graphics g) {
        if (frame == null || frame.size() == 0) {
            return; // Nothing to draw
        }

        int rectWidth = panelWidth / frame.size(); // Calculate the width of each rectangle
        int remainingPixels = panelWidth - (rectWidth * frame.size()); // Calculate remaining pixels
        int extraPixelsPerRect = remainingPixels / frame.size(); // Distribute remaining pixels evenly among rectangles
        int extraPixelsLeft = remainingPixels % frame.size(); // Calculate remaining pixels after even distribution

        for(int i = 0; i < frame.size(); i++) {
            HighlightRole role = frame.highlights().get(i);
            if (role == HighlightRole.READ) {
                g.setColor(Color.ORANGE);
            } else if (role == HighlightRole.WRITE) {
                g.setColor(Color.RED);
            } else if (role == HighlightRole.DONE) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(Color.WHITE);
            }

            int rectHeight = (int) ((double) frame.valueAt(i) / frame.size() * panelHeight);
            int rectY = panelHeight - rectHeight; // Invert the y-coordinate
            int rectX = i * rectWidth + extraPixelsPerRect * i; // Adjust x-coordinate to include gap and extra pixels
            if (i < extraPixelsLeft) {
                rectX += i; // Add one extra pixel for the first 'extraPixelsLeft' rectangles
            } else {
                rectX += extraPixelsLeft; // Distribute remaining pixels evenly among the remaining rectangles
            }
            g.fillRect(rectX, rectY, rectWidth + (i < extraPixelsLeft ? 1 : 0), rectHeight); // Add one extra pixel for the first 'extraPixelsLeft' rectangles
        }
    }

    public void update(AlgorithmFrame frame, String sortName, int stepTotal) {
        panelWidth = getWidth();
        panelHeight = getHeight();
        this.frame = frame;
        this.sortName = sortName;
        this.stepTotal = stepTotal;
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawArray(g);

        if (sortName == null) {
            return;
        }
        g.setColor(Color.CYAN);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        g.drawString(sortName, 10, 20);
        g.drawString(stepTotal + " steps", 10, 40);
    }
}
