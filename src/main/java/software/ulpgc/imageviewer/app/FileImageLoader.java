package software.ulpgc.imageviewer.app;

import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.image.ImageLoader;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Set;

public class FileImageLoader implements ImageLoader {
    private final File[] files;

    public FileImageLoader(File folder) {
        this.files = folder.listFiles(isImage());
    }

    private static final Set<String> imageExtensions = Set.of(".jpg", ".png", ".jpeg", ".bmp", ".tiff", ".gif");

    private static FilenameFilter isImage() {
        return (dir, name) -> {
            String lowerName = name.toLowerCase();
            return imageExtensions.stream().anyMatch(lowerName::endsWith);
        };
    }

    @Override
    public Image load() {
        if (files == null || files.length == 0) {
            return null;
        }
        return imageAt(0);
    }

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