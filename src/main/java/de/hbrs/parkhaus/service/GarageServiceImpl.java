package de.hbrs.parkhaus.service;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarId;
import de.hbrs.parkhaus.dto.Garage;
import de.hbrs.parkhaus.factory.CarFactory;
import de.hbrs.parkhaus.publisher.AbstractGaragePublisher;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class GarageServiceImpl extends AbstractGaragePublisher implements GarageService {

    protected final Garage garage;
    private GarageConfig config;
    private final Random random;
    private static final char COMMA = ',';

    public GarageServiceImpl(Garage garage, GarageConfig config) {
        this.garage = garage;
        this.config = config;
        this.random = new Random();
    }

    @Override
    public int enter(Car car) {
        int place = car.place();
        if(placeIsOccupied(place)) {
            place = locator();
            car.setPlace(place);
        }
        if(place > 0) garage.addCarToArrivedCars(car);
        return place;
    }

    @Override
    public Car undoEnter(CarId carId) {
        Car car = null;
        for (Car c : arrivedCars()) {
            if(c.id().equals(carId)) car = c;
        }
        if(car != null) garage.removeCarFromArrivedCars(car);
        return car;
    }

    @Override
    public Car leave(Car car) {
        garage.addCarToDepartedCars(car);
        return garage.removeCarFromArrivedCars(car);
    }

    @Override
    public Car undoLeave(CarId carId) {
        Car car = null;
        for (Car c : departedCars()) {
            if(c.id().equals(carId)) car = c;
        }
        if(car != null) {
            garage.removeCarFromDepartedCars(car);
            enter(CarFactory.cloneWithoutDuration(car));
        }
        return car;
    }

    @Override
    public List<Car> arrivedCars() {
        return this.garage.arrivedCars();
    }

    @Override
    public List<Car> departedCars() {
        return this.garage.departedCars();
    }

    @Override
    public boolean placeIsOccupied(int place) {
        if (place > config.max())
            throw new IndexOutOfBoundsException("Index " + place + " is out of bounds!");
        return garage
                .arrivedCars()
                .stream()
                .map(Car::place)
                .anyMatch(p -> p == place);
    }

    @Override
    public int locator() {
        List<Integer> places = arrivedCars().stream().map(Car::place).collect(Collectors.toList());
        int max = config.max(), rd = random.nextInt(max), pos;     // initial random position
        for (int i = 0; i < max; i++) {
            pos = (i + rd) % max + 1;
            if(!places.contains(pos)) return pos;
        }
        return -1;
    }

    @Override
    public String CarsState() {
        StringBuilder sb = new StringBuilder();
        for (Car car : arrivedCars()) {
            sb.append(car).append(COMMA);
        }
        for (Car car : departedCars()) {
            sb.append(car).append(COMMA);
        }
        String r = sb.toString();
        return r.substring(0, Math.max(0, r.length() - 1));
    }

    @Override
    public GarageConfig config() {
        return config;
    }

    @Override
    public GarageConfig configure(GarageConfig config) {
        GarageConfig ret = config();
        this.config = config;
        return ret;
    }
}
