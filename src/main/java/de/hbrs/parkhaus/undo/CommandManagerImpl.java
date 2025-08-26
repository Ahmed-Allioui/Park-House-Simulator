package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.util.StackImpl;

public class CommandManagerImpl implements CommandManager {

    private final GarageService garageService;
    private final StackImpl<CommandNode> stack;

    public CommandManagerImpl(GarageService garageService) {
        this.garageService = garageService;
        this.stack = new StackImpl<>();
    }

    @Override
    public void undo() {
        CommandNode actual = stack.prev();
        if(actual != null) actual.undo(garageService);
    }

    @Override
    public void redo() {
        CommandNode actual = stack.next();
        if(actual != null) actual.redo(garageService);
    }

    @Override
    public void addCommand(CommandNode commandNode) {
        stack.push(commandNode);
    }
}
