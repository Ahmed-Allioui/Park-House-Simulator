package de.hbrs.parkhaus.dto;

import java.time.LocalDateTime;
import java.time.ZoneId;

public abstract class CarAbstract implements Car {

    private static final Character SEPARATOR = '/';

    @Override
    public final LocalDateTime end() {
        LocalDateTime begin = begin();
        return begin != null ? begin.plusNanos((long) (duration() * 10e6)) : null;
    }

    @Override
    public final double price() {
        return duration() * clientCategory().priceFactor() * vehicleType().priceFactor() / 100.0;
    }

    @Override
    public final CarId id() {
        return new CarId(ticket());
    }

    @Override
    public String toString() {
        return "" + this.nr()
                + SEPARATOR + this.begin().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                + SEPARATOR + this.duration()
                + SEPARATOR + this.price() * 100
                + SEPARATOR + this.ticket()
                + SEPARATOR + this.color()
                + SEPARATOR + this.place()
                + SEPARATOR + this.clientCategory()
                + SEPARATOR + this.vehicleType()
                + SEPARATOR + this.license();
    }


}
