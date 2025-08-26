package de.hbrs.parkhaus.view;

public abstract class GainStatView extends AbstractStatView {

    protected double gain;

    @Override
    public String value() {
        return String.valueOf(gain);
    }

}
