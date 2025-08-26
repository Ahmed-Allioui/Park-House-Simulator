package de.hbrs.parkhaus.adapter;

import de.hbrs.parkhaus.dto.CarAbstract;
import de.hbrs.parkhaus.dto.Ticket;
import de.hbrs.parkhaus.dto.TicketImp;
import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import de.hbrs.parkhaus.parser.Parser;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class CarAdapter extends CarAbstract {

    private final String[] params;
    private final static int
            NR = 1,
            BEGIN = 2,
            DURATION = 3,
            TICKET = 5,
            COLOR = 6,
            PLACE = 7,
            CLIENT_CATEGORY = 8,
            VEHICLE_TYPE = 9,
            LICENSE = 10;

    public CarAdapter(String[] params) {
        this.params = params;
    }

    @Override
    public int nr() {
        return Parser.parseInt(params(NR));
    }

    @Override
    public LocalDateTime begin() {
        return Instant
                .ofEpochMilli(Parser.parseLong(params(BEGIN)))
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    @Override
    public int duration() {
        return Parser.parseInt(params(DURATION));
    }

    @Override
    public Ticket ticket() {
        return new TicketImp(params(TICKET));
    }

    @Override
    public String color() {
        return params(COLOR);
    }

    @Override
    public int place() {
        return Parser.parseInt(params(PLACE));
    }

    @Override
    public ClientCategory clientCategory() {
        return ClientCategory.getInstance(params(CLIENT_CATEGORY));
    }

    @Override
    public VehicleType vehicleType() {
        return VehicleType.getInstance(params(VEHICLE_TYPE));
    }

    @Override
    public String license() {
        return params(LICENSE);
    }

    @Override
    public void setPlace(int place) {
        if(PLACE < params.length) params[PLACE] = String.valueOf(place);
    }

    private String params(int index) {
        return (index < params.length) ? params[index] : "";
    }
}
