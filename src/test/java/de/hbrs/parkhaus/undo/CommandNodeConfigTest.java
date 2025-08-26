package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.dto.Garage;
import de.hbrs.parkhaus.dto.GarageImpl;
import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.service.GarageServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandNodeConfigTest {

    GarageService service;
    GarageConfig config1,config2;
    Garage garage;
    CommandNode underTest;


    @BeforeEach
    void setUp(){
        garage = new GarageImpl();
        config1 = new GarageConfigImpl(10,0,24,222,10);
        config2 = new GarageConfigImpl(0,0,0,0,0);
        service= new GarageServiceImpl(garage,config1);
        underTest = new CommandNodeConfig(config1);

    }
    @Test
    @DisplayName("test for the undo method")
    void undo() {
        service.configure(config2);
        underTest.undo(service);
        assertEquals(config1,service.config());
    }

    @Test
    @DisplayName("test for the redo method")
    void redo() {
        service.configure(config2);
        underTest.undo(service);
        underTest.redo(service);
        assertEquals(config2,service.config());
    }
}