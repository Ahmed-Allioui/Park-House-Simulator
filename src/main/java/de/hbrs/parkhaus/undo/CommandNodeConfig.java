package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.service.GarageService;

public class CommandNodeConfig implements CommandNode {

    private GarageConfig config;

    public CommandNodeConfig(GarageConfig config) {
        this.config = config;
    }

    @Override
    public void undo(GarageService service) {
        undoAndRedo(service);
    }

    @Override
    public void redo(GarageService service) {
        undoAndRedo(service);
    }

    private void undoAndRedo(GarageService service) {
        this.config = service.configure(this.config);
    }
}
