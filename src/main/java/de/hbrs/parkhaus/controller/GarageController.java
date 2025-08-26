package de.hbrs.parkhaus.controller;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.dto.Car;

import java.util.List;

public interface GarageController {

    /**
     * @param car is a car entering the garage
     * @return a locator
     */
    int enter(Car car);

    /**
     * @param car is a car which is leaving the garage
     * @return the leaving car
     */
    Car leave(Car car);

    /**
     * undo operation
     */
    void undo();

    /**
     * redo operation
     */
    void redo();

    /**
     * @return a list of car that are actually in the garage
     */
    List<Car> arrivedCars();

    /**
     * @return a list of cars that leaved the garage
     */
    List<Car> departedCars();

    /**
     * @return print the arrived cars in a form to be parsed by the front end
     * Format: Nr, timer begin, duration, price, Ticket, color, space, client category, vehicle type, license
     * Example: 1/1648465400000/_/_/Ticket1/#0d1e0a/2/any/PKW/1
     */
    String CarsState();


    /**
     * @return the configuration of the garage
     */
    GarageConfig config();

    /**
     * @param config is a configuration to be set
     */
    void configure(GarageConfig config);
}
