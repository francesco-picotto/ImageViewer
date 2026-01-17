package software.ulpgc.imageviewer.image;

/**
 * Strategy interface for loading images from different sources.
 * Allows the application to work with various image sources
 * (file system, mock data, network, etc.) without changing the core logic.
 */
public interface ImageLoader {
    /**
     * Loads and returns the first image from the source.
     * Returns null if no images are available.
     */
    Image load();
}