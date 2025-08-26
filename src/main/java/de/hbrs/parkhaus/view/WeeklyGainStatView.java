package de.hbrs.parkhaus.view;

import de.hbrs.parkhaus.dto.Car;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.WeekFields;
import java.util.Locale;

public class WeeklyGainStatView extends GainStatView {

    @Override
    public void update() {
        LocalDate monday = LocalDate.now().with(WeekFields.of(Locale.GERMANY).dayOfWeek(), 1L);
        LocalDate sunday = monday.plusDays(7);
        gain = this.publisher
                .departedCars()
                .stream()
                .filter(car -> {
                    LocalDate date =car.end().toLocalDate();
                    return date.compareTo(monday) >= 0 & date.compareTo(sunday) <= 0;
                })
                .map(Car::price)
                .reduce(Double::sum)
                .orElse(0.0d);
    }
}
