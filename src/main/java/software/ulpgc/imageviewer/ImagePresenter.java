package software.ulpgc.imageviewer;

import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.image.ImageDisplay;
import software.ulpgc.imageviewer.image.ImageDisplay.*;

public class ImagePresenter {
    private final ImageDisplay display;
    private Image image;

    public ImagePresenter(ImageDisplay display) {
        this.display = display;
        this.display.on((Shift) this::shift);
        this.display.on((Released) this::released);
    }

    private void shift(int offset) {
        display.clear();
        display.paint(image.id(), offset);
        if (offset > 0)
            display.paint(image.prev().id(), offset - display.getWidth());
        else
            display.paint(image.next().id(), display.getWidth() + offset);
    }

    private void released(int offset) {
        if (Math.abs(offset) >= display.getWidth() / 2)
            image = offset > 0 ? image.prev() : image.next();
        repaint();
    }

    public void show(Image image) {
        this.image = image;
        repaint();
    }

    public void showNext() {
        this.image = image.next();
        repaint();
    }

    public void showPrev() {
        this.image = image.prev();
        repaint();
    }

    private void repaint() {
        this.display.clear();
        this.display.paint(image.id(), 0);
    }
}