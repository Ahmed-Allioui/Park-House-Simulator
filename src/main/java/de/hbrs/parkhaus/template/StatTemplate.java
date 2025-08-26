package de.hbrs.parkhaus.template;

import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.service.GarageService;

import java.util.stream.Stream;

public interface StatTemplate {
    default Stream<Car> onInit(GarageService garageService){
        return garageService
                .departedCars()
                .stream();
    }

    default double calculate(GarageService garageService){
        return onStream(onInit(garageService));
    }
    double onStream(Stream<Car> stream);
}
