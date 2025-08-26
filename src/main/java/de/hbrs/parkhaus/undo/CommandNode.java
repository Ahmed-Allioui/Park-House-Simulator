package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.service.GarageService;

public interface CommandNode {

    /**
     * undo operation
     * @param service to be called to execute an undo operation
     */
    void undo(GarageService service);

    /**
     * undo operation
     * @param service to be called to execute a redo operation
     */
    void redo(GarageService service);
}
