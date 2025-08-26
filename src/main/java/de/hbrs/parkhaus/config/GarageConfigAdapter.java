package de.hbrs.parkhaus.config;

import de.hbrs.parkhaus.parser.Parser;

import static de.hbrs.parkhaus.util.Command.from;

public class GarageConfigAdapter extends GarageConfigAbstract implements GarageConfig {

    private final static int EVENT = 0, VALUE = 1;

    public GarageConfigAdapter(GarageConfig config, String[] params) {
        super(config.max(), config.openFrom(), config.openTo(), config.delay(), config.simulationSpeed());
        if(params.length > 2) {
            int value = Parser.parseInt(params[VALUE]);
            switch (from(params[EVENT])) {
                case CHANGE_MAX:
                    this.setMax(value); break;
                case CHANGE_OPEN_FROM:
                    this.setOpenFrom(value); break;
                case CHANGE_OPEN_TO:
                    this.setOpenTo(value); break;
                case CHANGE_DELAY:
                    this.setDelay(value); break;
                case CHANGE_SIMULATION_SPEED:
                    this.setSimulationSpeed(value); break;
                default:
            }
        }
    }
}
