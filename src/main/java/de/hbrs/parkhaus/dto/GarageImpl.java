package de.hbrs.parkhaus.dto;


import java.util.*;

public class GarageImpl implements Garage {

    private final List<Car> arrivedCars;
    private final List<Car> departedCars;

    public GarageImpl() {
        arrivedCars = new ArrayList<>();
        departedCars = new ArrayList<>();
    }

    @Override
    public List<Car> departedCars() {
        return departedCars;
    }

    @Override
    public List<Car> arrivedCars() {
        return arrivedCars;
    }

    @Override
    public void addCarToArrivedCars(Car car) {
        arrivedCars.add(car);
    }

    @Override
    public void addCarToDepartedCars(Car car) {
        departedCars.add(car);
    }

    @Override
    public Car removeCarFromArrivedCars(Car car) {
        arrivedCars.removeIf(c -> (c.equals(car)) );
        return car;
    }

    @Override
    public Car removeCarFromDepartedCars(Car car) {
        departedCars.remove(car);
        return car;
    }
}
