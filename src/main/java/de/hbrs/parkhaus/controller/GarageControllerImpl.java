package de.hbrs.parkhaus.controller;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.publisher.AbstractGaragePublisher;
import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.undo.*;

import java.util.List;

public class GarageControllerImpl extends AbstractGaragePublisher implements GarageController {

    protected final GarageService garageService;    // model
    private final CommandManager commandManager;

    public GarageControllerImpl(GarageService garageService) {
        this.garageService = garageService;
        commandManager = new CommandManagerImpl(garageService);
    }

    @Override
    public int enter(Car car) {
        int location = garageService.enter(car);
        update();
        commandManager.addCommand(new CommandNodeEnter(car.id()));
        return location;
    }

    @Override
    public Car leave(Car car) {
        Car leaved = garageService.leave(car);
        update();
        commandManager.addCommand(new CommandNodeLeave(car.id()));
        return leaved;
    }

    @Override
    public void undo() {
        this.commandManager.undo();
        update();
    }

    @Override
    public void redo() {
        this.commandManager.redo();
        update();
    }

    @Override
    public List<Car> arrivedCars() {
        return garageService.arrivedCars();
    }

    @Override
    public List<Car> departedCars() {
        return garageService.departedCars();
    }

    @Override
    public String CarsState() {
        return garageService.CarsState();
    }

    @Override
    public GarageConfig config() {
        return garageService.config();
    }

    @Override
    public void configure(GarageConfig config) {
        GarageConfig old = garageService.configure(config);
        commandManager.addCommand(new CommandNodeConfig(old));
    }


}
