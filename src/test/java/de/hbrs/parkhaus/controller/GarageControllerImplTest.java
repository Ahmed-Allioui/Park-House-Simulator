package de.hbrs.parkhaus.controller;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.dto.*;
import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.service.GarageServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GarageControllerImplTest {

    private static final int MAX = 3;
    private static final String color = "#012345";
    private static final ClientCategory clientCategory = ClientCategory.getInstance("Any");
    private static final VehicleType vehicleType = VehicleType.getInstance("PKW");
    private static final String license = "license123";
    private static final LocalDateTime now = LocalDateTime.now();
    private static final Car[] arrived = {
            new CarImpl(1, now, 0, 0, new TicketImp("d54d5g5d4fg45fgd3254"), color, 1, clientCategory, vehicleType, license),
            new CarImpl(2, now.plusSeconds(1), 0, 0, new TicketImp("d54d5g5d4fg45fgd3255"), color, 2, clientCategory, vehicleType, license),
            new CarImpl(3, now.plusSeconds(2), 0, 0, new TicketImp("d54d5g5d4fg45fgd3256"), color, 1, clientCategory, vehicleType, license),
    };
    private static final Car[] departed = {
            new CarImpl(1, now, 1569, 2690, new TicketImp("d54d5g5d4fg45fgd3254"), color, 1, clientCategory, vehicleType, license),
            new CarImpl(2, now.plusSeconds(1), 256, 569, new TicketImp("d54d5g5d4fg45fgd3255"), color, 2, clientCategory, vehicleType, license),
            new CarImpl(3, now.plusSeconds(2), 9433, 9433, new TicketImp("d54d5g5d4fg45fgd3256"), color, 1, clientCategory, vehicleType, license),
    };

    Garage garage;
    GarageConfig config;
    GarageController garageController;
    GarageService garageService;
    @BeforeEach
    void setUp() {
        garage = new GarageImpl();
        config = new GarageConfigImpl(MAX, 0,0,0,0);
        garageService = new GarageServiceImpl(garage, config);
        garageController = new GarageControllerImpl(garageService);
    }
    @Test
    @DisplayName("Test Method enter cars is successful")
    void enter() {

        for (Car car : arrived) {
           assertEquals(car.nr(),garageController.enter(car));
        }
    }

    @Test
    @DisplayName("Test Method leaving cars is successful")
    void leave() {
        for (Car car : departed) {
            assertEquals(car,garageController.leave(car));
        }
    }

    @Test
    @DisplayName("Test List of arrived Cars")
    void arrivedCars() {
        List<Car> arrivedList=new ArrayList<>();
        for (Car car : arrived) {
            garageController.enter(car);
            arrivedList.add(car);
        }
        assertEquals(arrivedList,garageController.arrivedCars());
    }

    @Test
    @DisplayName("Test List of departed Cars")
    void departedCars() {
        List<Car> departedList=new ArrayList<>();
        for (Car car : departed) {
            garageController.leave(car);
            departedList.add(car);
        }
        assertEquals(departedList,garageController.departedCars());
    }
}