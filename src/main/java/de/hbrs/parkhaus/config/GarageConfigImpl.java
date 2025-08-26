package de.hbrs.parkhaus.config;

public class GarageConfigImpl extends GarageConfigAbstract implements GarageConfig {

    public GarageConfigImpl(int max, int openFrom, int openTo, int delay, int simulationSpeed) {
        super(max, openFrom, openTo, delay, simulationSpeed);
    }
}
