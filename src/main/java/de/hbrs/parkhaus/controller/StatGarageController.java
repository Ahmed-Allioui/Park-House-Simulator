package de.hbrs.parkhaus.controller;

public interface StatGarageController extends GarageController {

    /**
     * @return the sum paid by all cars, that already leaved the garage
     */
    double sumPrice();

    /**
     * @return the minimum amount of money paid by cars, that already leaved the garage
     */
    double minPrice();

    /**
     * @return the maximum amount of money paid by cars, that already leaved the garage
     */
    double maxPrice();

    /**
     * @return the average amount of money paid by cars, that already leaved the garage
     */
    double avgPrice();

    /**
     * @return the average parking time
     */
    double avgTime();

    /**
     * This method build a chart in form of a JsonString. This chart corresponds to a bar chart and represents the
     * amount paid by every car.
     * @return a chart in form of a String.
     */
    String leavingCarsPricesChart();

    /**
     * @return the sum of the daily gain
     */
    String sumDailyGain();

    /**
     * @return the sum of the weekly gain
     */
    String sumWeeklyGain();

    /**
     * @return the actual costs of all cars in the garage
     */
    String actualCosts();
}
