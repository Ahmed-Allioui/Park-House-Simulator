package de.hbrs.parkhaus.publisher;

import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.view.View;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractGaragePublisher implements GaragePublisher {

    private final List<View> views = new ArrayList<>();

    @Override
    public void addView(View view) {
        this.views.add(view);
    }

    @Override
    public void update() {
        for (View view : views) {
            view.update();
        }
    }

    public abstract List<Car> arrivedCars();

    public abstract List<Car> departedCars();
}
