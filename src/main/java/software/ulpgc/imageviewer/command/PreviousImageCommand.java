package software.ulpgc.imageviewer.command;

import software.ulpgc.imageviewer.ImagePresenter;

public class PreviousImageCommand implements Command {
    private final ImagePresenter presenter;

    public PreviousImageCommand(ImagePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        presenter.showPrev();
    }
}