package bobds;

import javax.swing.border.Border;
import java.awt.*;

public class RoundedBorder implements Border {

    private int radius;

    public RoundedBorder(int radius) {
        this.radius = radius;
    }

    @Override
        public Insets getBorderInsets(Component c) {
        return new Insets(3, 3, 3, 3);
    }

    @Override
    public boolean isBorderOpaque() {
        return false;
    }

    @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(0x204065)); 
        g2.setStroke(new BasicStroke(3)); 

        g2.drawRoundRect(x + 1, y + 1, width - 3, height - 3, radius, radius);

        g2.dispose();
    }
}