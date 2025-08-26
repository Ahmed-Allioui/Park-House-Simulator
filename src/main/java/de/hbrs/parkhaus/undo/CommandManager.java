package de.hbrs.parkhaus.undo;

public interface CommandManager {

    /**
     * undo operation
     */
    void undo();

    /**
     * redo operation
     */
    void redo();

    /**
     * this method adds a pair <command, carId> to the history of commands
     * @param commandNode is a node to be added to the history
     */
    void addCommand(CommandNode commandNode);
}
