package software.ulpgc.imageviewer.image;

/**
 * View interface in the MVP pattern.
 * Defines the contract for displaying images and handling user gestures.
 * Separates the presentation logic from the UI implementation.
 */
public interface ImageDisplay {
    /**
     * Paints an image at the specified horizontal offset.
     * @param id The image identifier (typically file path)
     * @param offset Horizontal pixel offset for positioning
     */
    void paint(String id, int offset);

    /**
     * Returns the width of the display area in pixels.
     */
    int getWidth();

    /**
     * Clears all currently displayed images from the view.
     */
    void clear();

    /**
     * Registers a handler for drag/shift gestures.
     * @param shift The shift handler to be called during drag operations
     */
    void on(Shift shift);

    /**
     * Registers a handler for drag release events.
     * @param released The release handler to be called when drag ends
     */
    void on(Released released);

    /**
     * Functional interface for handling continuous drag/shift events.
     * Called repeatedly while the user drags the image.
     */
    interface Shift {
        Shift Null = offset -> {}; // Null object pattern for default behavior
        void offset(int offset);
    }

    /**
     * Functional interface for handling drag release events.
     * Called once when the user releases the drag gesture.
     */
    interface Released {
        Released Null = offset -> {}; // Null object pattern for default behavior
        void offset(int offset);
    }
}