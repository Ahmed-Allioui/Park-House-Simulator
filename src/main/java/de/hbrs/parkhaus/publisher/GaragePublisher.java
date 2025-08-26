package de.hbrs.parkhaus.publisher;

import de.hbrs.parkhaus.dto.Car;

import java.util.List;

public interface GaragePublisher extends Publisher {

    /**
     * @return a list of car that are actually in the garage
     */
    List<Car> arrivedCars();

    /**
     * @return a list of cars that leaved the garage
     */
    List<Car> departedCars();
}
