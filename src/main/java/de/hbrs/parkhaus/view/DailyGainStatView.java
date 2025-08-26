package de.hbrs.parkhaus.view;

import de.hbrs.parkhaus.dto.Car;

import java.time.LocalDate;

public class DailyGainStatView extends GainStatView {

    @Override
    public void update() {
        LocalDate today = LocalDate.now();
        gain = this.publisher
                .departedCars()
                .stream()
                .filter(car -> today.compareTo(car.end().toLocalDate()) == 0)
                .map(Car::price)
                .reduce(Double::sum)
                .orElse(0.0d);
    }
}
