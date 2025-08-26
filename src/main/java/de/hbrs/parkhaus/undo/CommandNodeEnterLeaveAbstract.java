package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarId;
import de.hbrs.parkhaus.service.GarageService;

abstract class CommandNodeEnterLeaveAbstract implements CommandNode {

    protected final CarId carId;
    protected Car car;

    protected CommandNodeEnterLeaveAbstract(CarId carId) {
        this.carId = carId;
    }

    @Override
    public void undo(GarageService service) {
        onFinishUndo(execUndo(service));
    }

    @Override
    public void redo(GarageService service) {
        execRedo(service);
        onFinishRedo();
    }

    private void onFinishUndo(Car car) {
        this.car = car;
    }

    private void onFinishRedo() {
        this.car = null;
    }

    abstract Car execUndo(GarageService service);

    abstract void execRedo(GarageService service);
}
