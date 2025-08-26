package de.hbrs.parkhaus.undo;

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

import static org.junit.jupiter.api.Assertions.*;

class CommandNodeEnterTest {
    private static final LocalDateTime now = LocalDateTime.now();

    private static final Car[] cars = {
            new CarImpl(1, now, 0, 0, new TicketImp("234j23k63363h3u33254"), "#ea77f0", 1, ClientCategory.getInstance("Mann"), VehicleType.getInstance("PKW"), "SU-N 12"),
            new CarImpl(2, now.plusSeconds(1), 0, 0, new TicketImp("kj234k23j4hk2j34"), "#2f4162", 2, ClientCategory.getInstance("Frau"), VehicleType.getInstance("PKW"), "SU-D 10"),
            new CarImpl(3, now.plusSeconds(2), 0, 0, new TicketImp("d54d5g5d4fg45fgd3256"), "#98c2fc", 3, ClientCategory.getInstance("Family"), VehicleType.getInstance("PKW"), "SU-I 15"),
    };

    Garage garage;
    GarageService service;
    CarId carid;
    CommandNodeEnter underTest;
    GarageConfig config;


    @BeforeEach
    void setUp(){
        garage = new GarageImpl();
        config = new GarageConfigImpl(10,0,24,0,1);
        service = new GarageServiceImpl(garage,config);
    }


    @Test
    @DisplayName("test for undo method")
    void undo() {
        for(Car car : cars){
            service.enter(car);
            underTest = new CommandNodeEnter(car.id());
            assertEquals(underTest.execUndo(service),car);
        }
    }

    @Test
    @DisplayName("test for redo method")
    void redo() {
        for(Car car : cars){
            service.enter(car);
            underTest = new CommandNodeEnter(car.id());
            underTest.undo(service);
            underTest.redo(service);
            assertEquals(car,service.arrivedCars().get(service.arrivedCars().indexOf(car)));
        }
    }
}