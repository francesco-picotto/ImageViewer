package software.ulpgc.imageviewer.image;

/**
 * Represents an image in a circular linked structure.
 * Each image knows its identifier and can navigate to adjacent images.
 * This interface enables navigation without exposing the underlying collection structure.
 */
public interface Image {
    /**
     * Returns the unique identifier for this image.
     * Typically the file path or a symbolic identifier.
     */
    String id();

    /**
     * Returns the next image in the circular sequence.
     */
    Image next();

    /**
     * Returns the previous image in the circular sequence.
     */
    Image prev();
}