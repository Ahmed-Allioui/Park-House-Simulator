package de.hbrs.parkhaus.undo;

import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.controller.GarageControllerImpl;
import de.hbrs.parkhaus.dto.*;
import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.service.GarageServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UndoRedoTest {
    private static final int MAX = 3;
    private static final String color = "#012345";
    private static final ClientCategory clientCategory = ClientCategory.getInstance("Any");
    private static final VehicleType vehicleType = VehicleType.getInstance("PKW");
    private static final String license = "license123";
    GarageImpl garage;
    GarageControllerImpl underTest;
    private static final LocalDateTime now = LocalDateTime.now();
    GarageService garageService;
    private final GarageConfigImpl config1 = new GarageConfigImpl(MAX, 0,0,0,0);
    private final GarageConfigImpl config2 = new GarageConfigImpl(10,0,24,222,10);





    private static final Car[] arrived = {
            new CarImpl(1, now, 0, 0, new TicketImp("d54d5g5d4fg45fgd3254"), color, 1, clientCategory, vehicleType, license),
            new CarImpl(2, now.minusDays(1), 0, 0, new TicketImp("d54d5g5d4fg45fgd3255"), color, 2, clientCategory, vehicleType, license),
            new CarImpl(3, now.minusSeconds(50), 0, 0, new TicketImp("d54d5g5d4fg45fgd3256"), color, 1, clientCategory, vehicleType, license),
    };
    private static final Car[] departed = {
            new CarImpl(1, now, 1569, 2690, new TicketImp("d54d5g5d4fg45fgd3254"), color, 1, clientCategory, vehicleType, license),
            new CarImpl(2, now.plusSeconds(1), 256, 569, new TicketImp("d54d5g5d4fg45fgd3255"), color, 2, clientCategory, vehicleType, license),
            new CarImpl(3, now.plusSeconds(2), 9433, 9433, new TicketImp("d54d5g5d4fg45fgd3256"), color, 1, clientCategory, vehicleType, license),
    };

    @BeforeEach
    void setUp() {
        garage = new GarageImpl();
        garageService= new GarageServiceImpl(garage, config1);
        underTest =new GarageControllerImpl(garageService);
    }

    @Test
    @DisplayName("check arrived car after undo command do not exists in arrived list ")
    void undo_enter() {

        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (int i=arrived.length-1; i>=0;i--) {
            underTest.undo();
            assertFalse(underTest.arrivedCars().contains(arrived[i]));
        }
    }

    @Test
    @DisplayName("arrived car after redo command exists in arrived list ")
    void redo_enter() {

        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : arrived) {
            underTest.undo();
        }
        for (Car car : arrived) {
            underTest.redo();
            assertTrue(underTest.arrivedCars().contains(car));
        }
    }

    @Test
    @DisplayName("departed car after undo command do not exists in departed list ")
    void undo_leave() {

        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (int i=departed.length-1; i>=0;i--) {
            underTest.undo();
            assertFalse(underTest.arrivedCars().contains(departed[i]));
        }
    }

    @Test
    @DisplayName("departed car after redo command exists in departed list und do not exists in arrived List")
    void redo_leave() {

        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
        }
        for (Car car : arrived) {
            underTest.undo();
        }
        for (Car car : departed) {
            underTest.redo();
            assertTrue(underTest.departedCars().contains(car));
            assertFalse(underTest.arrivedCars().contains(car));
        }
    }

    @Test
    @DisplayName("Check size after undo command")
    void arrivedCarsSize_after_undo_enter() {

        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (int i=2; i>=0;i--) {
            underTest.undo();
            assertEquals(i, underTest.arrivedCars().size());
        }
    }

    @Test
    @DisplayName("Check size after undo_leave command")

    void arrivedAndDepartedCarsSize_after_undo_leave() {
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
        }
        for (int i=0; i<4;i++) {

            assertEquals(i, underTest.arrivedCars().size());
            assertEquals(3-i, underTest.departedCars().size());
            underTest.undo();
        }
    }

    @Test
    @DisplayName("Check size after redo_enter command")

    void arrivedCarsSize_after_redo_enter() {
        int i=0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : arrived) {
            underTest.undo();
        }
        for (Car car : arrived) {
            underTest.redo();
            assertEquals(++i, underTest.arrivedCars().size());
        }
    }

    @Test
    @DisplayName("Check size after redo_leave")
    void departedCarsSize_after_redo_leave() {
        int i=0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
        }
        for (Car ignored : arrived) {
            underTest.undo();
        }
        for (Car ignored : arrived) {
            underTest.redo();
            assertEquals(++i, underTest.departedCars().size());
        }
        underTest.redo();
        assertEquals(departed.length, underTest.departedCars().size());
    }
    @Test
    @DisplayName("test for the config method")
    void configUndoTest(){
        underTest.configure(config2);
        underTest.undo();
        assertEquals(config1,underTest.config());
    }
    @Test
    @DisplayName("test for the config method")
    void configUndoTest_successiveCalls_sameOrder(){
        underTest.configure(config2);
        underTest.configure(config1);
        underTest.undo();
        assertEquals(config2,underTest.config());
        underTest.undo();
        assertEquals(config1,underTest.config());
    }
    @Test
    @DisplayName("test for the config method")
    void configUndoTest_excessiveUndoCalls_initialConfigRemains(){
        underTest.configure(config2);
        underTest.undo();
        assertEquals(config1,underTest.config());
        underTest.undo();
        assertEquals(config1,underTest.config());
    }
    @Test
    @DisplayName("test for the config method")
    void configRedoTest(){
        underTest.configure(config2);
        underTest.undo();
        assertEquals(config1,underTest.config());
        underTest.redo();
        assertEquals(config2,underTest.config());
    }
    @Test
    @DisplayName("test for the config method")
    void configRedoTest_successiveCalls_sameOrder(){
        underTest.configure(config2);
        underTest.configure(config1);
        underTest.undo();
        assertEquals(config2,underTest.config());
        underTest.undo();
        assertEquals(config1,underTest.config());
        underTest.redo();
        assertEquals(config2,underTest.config());
        underTest.redo();
        assertEquals(config1,underTest.config());
    }
    @Test
    @DisplayName("test for the config method")
    void configRedoTest_excessiveRedoCalls_initialConfigRemains(){
        underTest.configure(config2);
        underTest.undo();
        assertEquals(config1,underTest.config());
        underTest.redo();
        underTest.redo();
        assertEquals(config2,underTest.config());

    }
}