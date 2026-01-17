package software.ulpgc.imageviewer.command;

import software.ulpgc.imageviewer.ImagePresenter;

/**
 * Command to navigate to the previous image in the collection.
 * Implements the Command pattern to decouple the UI action from the business logic.
 */
public class PreviousImageCommand implements Command {
    private final ImagePresenter presenter;

    public PreviousImageCommand(ImagePresenter presenter) {
        this.presenter = presenter;
    }

    /**
     * Executes the command to show the previous image.
     */
    @Override
    public void execute() {
        presenter.showPrev();
    }
}