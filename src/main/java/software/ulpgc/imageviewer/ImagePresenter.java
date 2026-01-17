package software.ulpgc.imageviewer;

import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.image.ImageDisplay;
import software.ulpgc.imageviewer.image.ImageDisplay.*;

/**
 * Presenter in the MVP (Model-View-Presenter) pattern.
 * Coordinates between the Image model and ImageDisplay view.
 * Handles gesture navigation logic and button commands.
 */
public class ImagePresenter {
    private final ImageDisplay display;
    private Image image;

    /**
     * Creates a presenter and registers gesture handlers.
     * @param display The view component for displaying images
     */
    public ImagePresenter(ImageDisplay display) {
        this.display = display;
        // Register handlers using method references
        this.display.on((Shift) this::shift);
        this.display.on((Released) this::released);
    }

    /**
     * Handles continuous drag/shift gestures.
     * Shows current image at offset position and adjacent images for smooth transition.
     * @param offset Horizontal pixel offset from drag gesture
     */
    private void shift(int offset) {
        display.clear();
        display.paint(image.id(), offset);

        // Show previous image when dragging right
        if (offset > 0)
            display.paint(image.prev().id(), offset - display.getWidth());
            // Show next image when dragging left
        else
            display.paint(image.next().id(), display.getWidth() + offset);
    }

    /**
     * Handles drag release event.
     * Changes to adjacent image if drag exceeds half the display width.
     * @param offset Final horizontal pixel offset when drag is released
     */
    private void released(int offset) {
        if (Math.abs(offset) >= display.getWidth() / 2)
            image = offset > 0 ? image.prev() : image.next();
        repaint();
    }

    /**
     * Displays the specified image.
     * @param image The image to show
     */
    public void show(Image image) {
        this.image = image;
        repaint();
    }

    /**
     * Navigates to and displays the next image.
     * Called by the NextImageCommand.
     */
    public void showNext() {
        this.image = image.next();
        repaint();
    }

    /**
     * Navigates to and displays the previous image.
     * Called by the PreviousImageCommand.
     */
    public void showPrev() {
        this.image = image.prev();
        repaint();
    }

    /**
     * Repaints the display with the current image at default position.
     */
    private void repaint() {
        this.display.clear();
        this.display.paint(image.id(), 0);
    }
}