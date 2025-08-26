package de.hbrs.parkhaus.config;

public interface GarageConfig {

    /**
     * @return the maximum number of cars in the park
     */
    int max();

    /**
     * @return at which hour will the garage be opened.
     */
    int openFrom();

    /**
     * @return at which hour will the garage be closed.
     */
    int openTo();

    /**
     * @return the delay
     */
    int delay();

    /**
     * @return the simulation speed
     */
    int simulationSpeed();

    /**
     * @param max a value for max to be set
     */
    void setMax(int max);

    /**
     * @param openFrom a value for openFrom to be set
     */
    void setOpenFrom(int openFrom);

    /**
     * @param openTo a value for openTo to be set
     */
    void setOpenTo(int openTo);

    /**
     * @param delay a value for delay to be set
     */
    void setDelay(int delay);

    /**
     * @param simulationSpeed a value for simulationSpeed to be set
     */
    void setSimulationSpeed(int simulationSpeed);
}
