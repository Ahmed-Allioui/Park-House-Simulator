package de.hbrs.parkhaus.config;

public abstract class GarageConfigAbstract implements GarageConfig {

    private final static char SEPARATOR = ',';
    private int max;
    private int openFrom;
    private int openTo;
    private int delay;
    private int simulationSpeed;

    protected GarageConfigAbstract(int max, int openFrom, int openTo, int delay, int simulationSpeed) {
        this.max = max;
        this.openFrom = openFrom;
        this.openTo = openTo;
        this.delay = delay;
        this.simulationSpeed = simulationSpeed;
    }

    @Override
    public int max() {
        return max;
    }

    @Override
    public int openFrom() {
        return openFrom;
    }

    @Override
    public int openTo() {
        return openTo;
    }

    @Override
    public int delay() {
        return delay;
    }

    @Override
    public int simulationSpeed() {
        return simulationSpeed;
    }

    @Override
    public void setMax(int max) {
        this.max = max;
    }

    @Override
    public void setOpenFrom(int openFrom) {
        this.openFrom = openFrom;
    }

    @Override
    public void setOpenTo(int openTo) {
        this.openTo = openTo;
    }

    @Override
    public void setDelay(int delay) {
        this.delay = delay;
    }

    @Override
    public void setSimulationSpeed(int simulationSpeed) {
        this.simulationSpeed = simulationSpeed;
    }

    @Override
    public String toString() {
        return String.valueOf(max) +
                SEPARATOR + openFrom +
                SEPARATOR + openTo +
                SEPARATOR + delay +
                SEPARATOR + simulationSpeed;
    }

}
