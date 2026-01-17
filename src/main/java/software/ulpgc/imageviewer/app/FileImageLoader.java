package software.ulpgc.imageviewer.app;

import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.image.ImageLoader;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Set;

/**
 * Loads images from the file system.
 * Scans a directory for supported image formats and creates a circular
 * navigation structure. Implements the Strategy pattern via ImageLoader interface.
 */
public class FileImageLoader implements ImageLoader {
    private final File[] files;

    public FileImageLoader(File folder) {
        this.files = folder.listFiles(isImage());
    }

    // Supported image file extensions
    private static final Set<String> imageExtensions = Set.of(".jpg", ".png", ".jpeg", ".bmp", ".tiff", ".gif");

    /**
     * Creates a filename filter that accepts only image files.
     */
    private static FilenameFilter isImage() {
        return (dir, name) -> {
            String lowerName = name.toLowerCase();
            return imageExtensions.stream().anyMatch(lowerName::endsWith);
        };
    }

    /**
     * Loads the first image from the directory.
     * Returns null if the directory is empty or contains no valid images.
     */
    @Override
    public Image load() {
        if (files == null || files.length == 0) {
            return null;
        }
        return imageAt(0);
    }

    /**
     * Creates an Image instance at the specified index with circular navigation.
     * Uses anonymous inner class to create a self-contained navigation structure.
     */
    private Image imageAt(int i) {
        return new Image() {
            @Override
            public String id() {
                return files[i].getAbsolutePath();
            }

            @Override
            public Image next() {
                return imageAt((i + 1) % files.length);
            }

            @Override
            public Image prev() {
                return imageAt((i - 1 + files.length) % files.length);
            }
        };
    }
}