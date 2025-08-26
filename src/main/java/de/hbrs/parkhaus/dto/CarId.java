package de.hbrs.parkhaus.dto;

import java.util.Objects;

public class CarId {

    private final Ticket ticket;

    public CarId(Ticket ticket) {
        this.ticket = ticket;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CarId carId = (CarId) o;
        return Objects.equals(ticket, carId.ticket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticket);
    }
}
