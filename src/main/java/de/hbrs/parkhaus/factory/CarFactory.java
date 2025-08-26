package de.hbrs.parkhaus.factory;

import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarImpl;

public class CarFactory {

    public static Car cloneWithoutDuration(Car car) {
        if(car == null) return null;
        return new CarImpl(car.nr(), car.begin(), 0, car.price(), car.ticket(), car.color(), car.place(),
                car.clientCategory(), car.vehicleType(), car.license());
    }
}
