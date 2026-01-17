package software.ulpgc.imageviewer.swing;

import software.ulpgc.imageviewer.image.ImageDisplay;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Swing implementation of the ImageDisplay interface.
 * Handles rendering of images and gesture detection for drag navigation.
 * Automatically scales images to fit the display while maintaining aspect ratio.
 */
public class SwingImageDisplay extends JPanel implements ImageDisplay {
    private Shift shift = Shift.Null;
    private Released released = Released.Null;
    private int initShift;
    private List<Paint> paints = new ArrayList<>();

    public SwingImageDisplay() {
        this.addMouseListener(mouseListener());
        this.addMouseMotionListener(mouseMotionListener());
    }

    /**
     * Creates a mouse listener for detecting drag start and release.
     */
    private MouseListener mouseListener() {
        return new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {}

            @Override
            public void mousePressed(MouseEvent e) {
                initShift = e.getX(); // Store initial X position
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Calculate drag offset and notify handler
                released.offset(e.getX() - initShift);
            }

            @Override
            public void mouseEntered(MouseEvent e) {}

            @Override
            public void mouseExited(MouseEvent e) { }
        };
    }

    /**
     * Creates a mouse motion listener for tracking drag movement.
     */
    private MouseMotionListener mouseMotionListener() {
        return new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // Calculate current offset and notify handler
                shift.offset(e.getX() - initShift);
            }

            @Override
            public void mouseMoved(MouseEvent e) {}
        };
    }

    /**
     * Adds an image to be painted at the specified offset.
     * @param id Image identifier (file path or color name)
     * @param offset Horizontal pixel offset for positioning
     */
    @Override
    public void paint(String id, int offset) {
        paints.add(new Paint(id, offset));
        repaint();
    }

    /**
     * Removes all images from the paint queue.
     */
    @Override
    public void clear() {
        paints.clear();
    }

    /**
     * Renders all queued images to the display.
     * Overrides JPanel's paint method.
     */
    @Override
    public void paint(Graphics g) {
        // Fill background with black
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Draw each queued image
        for (Paint paint : paints) {
            BufferedImage image = loadImage(paint.id);
            if (image != null) {
                drawScaledImage(g, image, paint.offset);
            }
        }
    }

    /**
     * Loads an image from the file system.
     * @param path Absolute path to the image file
     * @return The loaded BufferedImage, or null if loading fails
     */
    private BufferedImage loadImage(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.err.println("Error loading image: " + path);
            return null;
        }
    }

    /**
     * Draws an image scaled to fit the display while maintaining aspect ratio.
     * Centers the image both horizontally and vertically.
     * @param g Graphics context for drawing
     * @param image The image to draw
     * @param offsetX Horizontal offset for positioning (used during drag)
     */
    private void drawScaledImage(Graphics g, BufferedImage image, int offsetX) {
        int panelWidth = this.getWidth();
        int panelHeight = this.getHeight();

        int imgWidth = image.getWidth();
        int imgHeight = image.getHeight();

        // Calculate scale to fit image in panel while maintaining aspect ratio
        double scaleX = (double) panelWidth / imgWidth;
        double scaleY = (double) panelHeight / imgHeight;
        double scale = Math.min(scaleX, scaleY); // Use smaller scale to fit entirely

        int scaledWidth = (int) (imgWidth * scale);
        int scaledHeight = (int) (imgHeight * scale);

        // Center the image with offset for drag gesture
        int x = offsetX + (panelWidth - scaledWidth) / 2;
        int y = (panelHeight - scaledHeight) / 2;

        g.drawImage(image, x, y, scaledWidth, scaledHeight, null);
    }

    /**
     * Registers the shift gesture handler.
     */
    @Override
    public void on(Shift shift) {
        this.shift = shift != null ? shift : Shift.Null;
    }

    /**
     * Registers the release gesture handler.
     */
    @Override
    public void on(Released released) {
        this.released = released != null ? released : Released.Null;
    }

    /**
     * Record to store image ID and display offset.
     */
    private record Paint(String id, int offset) {
    }
}