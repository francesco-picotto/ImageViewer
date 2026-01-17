package software.ulpgc.imageviewer.command;

/**
 * Command interface following the Command design pattern.
 * Encapsulates a request as an object, allowing parameterization of clients
 * with different requests and support for undoable operations.
 */
public interface Command {
    /**
     * Executes the command action.
     */
    void execute();
}