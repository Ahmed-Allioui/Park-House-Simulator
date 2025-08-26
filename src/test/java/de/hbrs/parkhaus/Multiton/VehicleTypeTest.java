package de.hbrs.parkhaus.Multiton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTypeTest {

    @Test
    void getInstance() {
        assertEquals("PKW", VehicleType.getInstance("PKW").getName());
        assertEquals("Pickup", VehicleType.getInstance("Pickup").getName());
        assertEquals("SUV", VehicleType.getInstance("SUV").getName());
        assertEquals("Zweirad", VehicleType.getInstance("Zweirad").getName());
        assertEquals("Trike", VehicleType.getInstance("Trike").getName());
        assertEquals("Quad", VehicleType.getInstance("Quad").getName());
    }
}