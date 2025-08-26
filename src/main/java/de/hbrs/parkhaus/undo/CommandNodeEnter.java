package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarId;
import de.hbrs.parkhaus.service.GarageService;

public class CommandNodeEnter extends CommandNodeEnterLeaveAbstract {

    public CommandNodeEnter(CarId carId) {
        super(carId);
    }

    @Override
    Car execUndo(GarageService service) {
        return service.undoEnter(carId);
    }

    @Override
    void execRedo(GarageService service) {
        if(car == null) return;
        service.enter(car);
    }
}
