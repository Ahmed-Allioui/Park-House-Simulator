package de.hbrs.parkhaus.factory;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.controller.StatGarageController;
import de.hbrs.parkhaus.controller.StatGarageControllerImpl;
import de.hbrs.parkhaus.dto.GarageImpl;
import de.hbrs.parkhaus.service.StatGarageServiceImpl;

public class StatGarageControllerFactory {

    public static StatGarageController create(GarageConfig config) {
        GarageImpl garage = new GarageImpl();
        StatGarageServiceImpl service = new StatGarageServiceImpl(garage, config);
        return new StatGarageControllerImpl(service);
    }
}
