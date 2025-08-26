package de.hbrs.parkhaus.controller;

import de.hbrs.parkhaus.service.StatGarageService;
import de.hbrs.parkhaus.view.ActualCostsStatView;
import de.hbrs.parkhaus.view.DailyGainStatView;
import de.hbrs.parkhaus.view.StatView;
import de.hbrs.parkhaus.view.WeeklyGainStatView;

public class StatGarageControllerImpl extends GarageControllerImpl implements StatGarageController {

    StatView dailyGainView;                 // view
    StatView weeklyGainView;                // view
    StatView actualCostsView;

    public StatGarageControllerImpl(StatGarageService garageService) {
        super(garageService);
        this.dailyGainView = new DailyGainStatView();
        this.weeklyGainView = new WeeklyGainStatView();
        this.actualCostsView = new ActualCostsStatView();
        dailyGainView.subscribe(this);
        weeklyGainView.subscribe(this);
        actualCostsView.subscribe(this);
    }

    @Override
    public double sumPrice() {
        return ((StatGarageService)garageService).sumPrice();
    }

    @Override
    public double minPrice() {
        return ((StatGarageService)garageService).minPrice();
    }

    @Override
    public double maxPrice() {
        return ((StatGarageService)garageService).maxPrice();
    }

    @Override
    public double avgPrice() {
        return ((StatGarageService)garageService).avgPrice();
    }

    @Override
    public double avgTime() {
        return ((StatGarageService)garageService).avgTime();
    }

    @Override
    public String leavingCarsPricesChart() {
        return ((StatGarageService)garageService).leavingCarsPricesChart();
    }

    @Override
    public String sumDailyGain() {
        return dailyGainView.value();
    }

    @Override
    public String sumWeeklyGain() {
        return weeklyGainView.value();
    }

    @Override
    public String actualCosts() {
        return actualCostsView.value();
    }
}
