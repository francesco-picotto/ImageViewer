package software.ulpgc.imageviewer.mocks;

import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.image.ImageLoader;

/**
 * Mock implementation of ImageLoader for testing and demonstration.
 * Returns colored rectangles (red, green, blue) instead of actual images.
 * Useful for running the application without requiring image files.
 */
public class MockImageLoader implements ImageLoader {
    private final String[] ids = new String[] {"red", "green", "blue"};

    /**
     * Loads the first mock image (red).
     */
    @Override
    public Image load() {
        return imageAt(0);
    }

    /**
     * Creates a mock Image at the specified index with circular navigation.
     */
    private Image imageAt(int i) {
        return new Image() {
            @Override
            public String id() {
                return ids[i];
            }

            @Override
            public Image next() {
                return imageAt((i + 1) % ids.length);
            }

            @Override
            public Image prev() {
                return imageAt(i > 0 ? i - 1 : ids.length - 1);
            }
        };
    }
}