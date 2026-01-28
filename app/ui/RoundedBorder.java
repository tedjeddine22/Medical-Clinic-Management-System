package ui;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import javax.swing.*;

public class RoundedBorder extends AbstractBorder {
    private final int radius;

    public RoundedBorder(int radius) {
        this.radius = radius;
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(radius, radius, radius, radius);  // adjust the padding
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        g.setColor(Color.BLUE);  // You can change the border color
        g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);  // Draw the rounded rectangle
    }
}

