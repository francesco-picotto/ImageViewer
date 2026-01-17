package software.ulpgc.imageviewer.command;

import software.ulpgc.imageviewer.ImagePresenter;

/**
 * Command to navigate to the next image in the collection.
 * Implements the Command pattern to decouple the UI action from the business logic.
 */
public class NextImageCommand implements Command {
    private final ImagePresenter presenter;

    public NextImageCommand(ImagePresenter presenter) {
        this.presenter = presenter;
    }

    /**
     * Executes the command to show the next image.
     */
    @Override
    public void execute() {
        presenter.showNext();
    }
}