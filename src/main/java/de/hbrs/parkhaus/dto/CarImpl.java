package de.hbrs.parkhaus.dto;

import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;

import java.time.LocalDateTime;
import java.util.Objects;

public class CarImpl extends CarAbstract {

    private final int nr;
    private final LocalDateTime begin;
    private final int duration;
    private final Ticket ticket;
    private final String color;
    private final ClientCategory clientCategory;
    private final VehicleType vehicleType;
    private final String license;
    private int place;

    public CarImpl(Car adapter) {
        this.nr = adapter.nr();
        this.begin = adapter.begin();
        this.color = adapter.color();
        this.clientCategory = adapter.clientCategory();
        this.vehicleType = adapter.vehicleType();
        this.license = adapter.license();
        this.duration = adapter.duration();
        this.ticket = adapter.ticket();
        this.place = adapter.place();
    }

    public CarImpl(int nr, LocalDateTime begin, int duration, double price, Ticket ticket, String color,
                   int place, ClientCategory clientCategory, VehicleType vehicleType, String license) {
        this.nr = nr;
        this.begin = begin;
        this.color = color;
        this.clientCategory = clientCategory;
        this.vehicleType = vehicleType;
        this.license = license;
        this.duration = duration;
        this.ticket = ticket;
        this.place = place;
    }

    @Override
    public int nr() {
        return nr;
    }

    @Override
    public LocalDateTime begin() {
        return begin;
    }

    @Override
    public int duration() {
        return duration;
    }

    @Override
    public Ticket ticket() {
        return ticket;
    }

    @Override
    public String color() {
        return color;
    }

    @Override
    public int place() {
        return place;
    }

    @Override
    public ClientCategory clientCategory() {
        return clientCategory;
    }

    @Override
    public VehicleType vehicleType() {
        return vehicleType;
    }

    @Override
    public String license() {
        return license;
    }

    @Override
    public void setPlace(int place) {
        this.place = place;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CarImpl carImpl = (CarImpl) o;
        return Objects.equals(id(), carImpl.id());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id());
    }
}