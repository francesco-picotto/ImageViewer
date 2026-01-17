package software.ulpgc.imageviewer.image;

public interface Image {
    String id();
    Image next();
    Image prev();

}
