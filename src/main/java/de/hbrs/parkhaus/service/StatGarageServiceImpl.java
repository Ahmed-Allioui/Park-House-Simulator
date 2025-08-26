package de.hbrs.parkhaus.service;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.Garage;
import de.hbrs.parkhaus.factory.JsonBuilder;
import de.hbrs.parkhaus.template.StatTemplates;

import java.util.List;
import java.util.stream.Collectors;

public class StatGarageServiceImpl extends GarageServiceImpl implements StatGarageService {

    public StatGarageServiceImpl(Garage garage, GarageConfig config) {
        super(garage, config);
    }

    @Override
    public double sumPrice() {
        return StatTemplates.SUM_PRICE.calculate(this);
    }

    @Override
    public double minPrice() {
        return StatTemplates.MIN_PRICE.calculate(this);
    }

    @Override
    public double maxPrice() {
        return StatTemplates.MAX_PRICE.calculate(this);

    }

    @Override
    public double avgPrice() {
        return StatTemplates.AVG_PRICE.calculate(this);

    }

    @Override
    public double avgTime() {
        return StatTemplates.AVG_TIME.calculate(this);
    }

    @Override
    public String leavingCarsPricesChart() {
        List<Car> departedCars = garage.departedCars();
        List<Object> x = departedCars.stream().map(carIF -> "Car_" + carIF.nr()).collect(Collectors.toList());
        List<Double> y = departedCars.stream().map(Car::price).collect(Collectors.toList());
        return JsonBuilder.buildChartJson(x, y, "bar");
    }
}
