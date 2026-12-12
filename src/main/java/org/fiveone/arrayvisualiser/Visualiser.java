package org.fiveone.arrayvisualiser;

import javax.swing.*;
import java.awt.*;

public class Visualiser extends JPanel {
    private int[] array;
    // public Color[] elementColors; // Element colours will be unused for testing purposes
    private String sortName;

    private int panelWidth;
    private int panelHeight;

    public Visualiser(int width, int height) {
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(width, height));
    }

    private void drawArray(Graphics g) {
        if (array == null || array.length == 0) {
            return; // Nothing to draw
        }

        int rectWidth = panelWidth / array.length; // Calculate the width of each rectangle
        int remainingPixels = panelWidth - (rectWidth * array.length); // Calculate remaining pixels
        int extraPixelsPerRect = remainingPixels / array.length; // Distribute remaining pixels evenly among rectangles
        int extraPixelsLeft = remainingPixels % array.length; // Calculate remaining pixels after even distribution

        for(int i = 0; i < array.length; i++) {
            // g.setColor(elementColors[i]);
            int rectHeight = (int) ((double) array[i] / array.length * panelHeight);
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

    public void update(int[] array, String sortName) {
        panelWidth = getWidth();
        panelHeight = getHeight();
        this.array = array;
        this.sortName = sortName;
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        drawArray(g);

        if (sortName == null) {
            return;
        }
        g.setColor(Color.CYAN);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        g.drawString(sortName, 10, 20);
    }
}
