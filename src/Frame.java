import java.awt.*;
import javax.swing.*;

public class Frame extends JFrame {
    private final Camera cam;

    public Frame(Camera cam, int width, int height) {
        this.cam = cam;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);
        setSize(width, height);
        setLocationRelativeTo(null);

        // Use custom panel for drawing
        add(new RenderPanel());
        setVisible(true);
    }

    private class RenderPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); // clears properly
            Graphics2D g2d = (Graphics2D) g;

            boolean[][] render = cam.getRender();
            for (int x = 0; x < getWidth(); x++) {
                for (int y = 0; y < getHeight(); y++) {
                    if (render[x][y]) {
                        g2d.fillRect(x, getHeight() - y, 1, 1);
                    }
                }
            }
        }
    }

    public void updateFrame() {
        repaint(); // triggers the panel repaint
    }
}
