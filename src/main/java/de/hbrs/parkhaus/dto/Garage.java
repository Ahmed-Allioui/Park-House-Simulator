package de.hbrs.parkhaus.dto;

import java.util.List;

public interface Garage {

    /**
     * @return a list of cars that actually exists in the garage
     */
    List<Car> arrivedCars();

    /**
     * @return a list of cars that leaved the garage
     */
    List<Car> departedCars();

    /**
     * add a car to the list of parking cars
     * @param car is a car to add
     */
    void addCarToArrivedCars(Car car);

    /**
     * add a car to the list of cars that leaved
     * @param car is a car to add
     */
    void addCarToDepartedCars(Car car);

    /**
     * remove a car from the list of parking cars
     * @param car is a car to remove
     * @return the removed car
     */
    Car removeCarFromArrivedCars(Car car);

    /**
     * remove a car from the list of cars that leaved
     * @param car is a car to remove
     * @return the removed car
     */
    Car removeCarFromDepartedCars(Car car);
}
