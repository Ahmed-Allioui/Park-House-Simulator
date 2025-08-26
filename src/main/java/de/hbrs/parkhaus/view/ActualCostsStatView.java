package de.hbrs.parkhaus.view;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

public class ActualCostsStatView extends AbstractStatView {

    private String value;

    @Override
    public String value() {
        return value;
    }

    @Override
    public void update() {
        LocalDateTime now = LocalDateTime.now();
        value = publisher
                .arrivedCars()
                .stream()
                .map(car -> "Car_" + car.nr() + "_" + car.place() + " = " + ChronoUnit.MILLIS.between(car.begin(), now))
                .collect(Collectors.toList())
                .toString();
    }
}
