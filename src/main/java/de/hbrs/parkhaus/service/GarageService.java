package de.hbrs.parkhaus.service;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarId;
import de.hbrs.parkhaus.publisher.GaragePublisher;

public interface GarageService extends GaragePublisher {

    /**
     * @param car is a car entering the garage
     * @return a locator
     */
    int enter(Car car);

    /**
     * @param carId is the id of the car
     * @return car that entered the garage by undo operation
     */
    Car undoEnter(CarId carId);

    /**
     * @param car is a car which is leaving the garage
     * @return the leaving car
     */
    Car leave(Car car);

    /**
     * @param carId is the id of the car
     * @return car that leaved the garage by undo operation
     */
    Car undoLeave(CarId carId);

    /**
     * verify if the place is already occupied or not
     * @param place is the place number
     * @return true if the place is occupied, otherwise false.
     */
    boolean placeIsOccupied(int place);

    /**
     * @return a place number if the chosen place is occupied
     */
    int locator();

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
    GarageConfig configure(GarageConfig config);

}
