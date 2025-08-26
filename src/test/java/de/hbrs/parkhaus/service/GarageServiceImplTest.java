package de.hbrs.parkhaus.service;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.dto.*;
import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GarageServiceImplTest {

    private GarageService underTest;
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
    private static final Car notExistingCar =
            new CarImpl(1, now, 569, 1026, new TicketImp("..."), color, 1, clientCategory, vehicleType, license);

    @BeforeEach
    void setUp() {
        Garage garage = new GarageImpl();
        GarageConfig config = new GarageConfigImpl(MAX, 0,0,0,0);
        underTest = new GarageServiceImpl(garage, config);
    }

    @Test
    @DisplayName("the number of entering cars should be correct")
    void enter() {
        for (int i = 0; i < arrived.length; i++) {
            underTest.enter(arrived[i]);
            assertEquals( i + 1, underTest.arrivedCars().size());
        }
    }

    @Test
    @DisplayName("the entered cars are correct")
    void cars() {
        for (int i = 0; i < arrived.length; i++) {
            underTest.enter(arrived[i]);
            List<Car> cars = underTest.arrivedCars();
            for (int j = 0; j <= i; j++) {
                assertTrue(cars.contains(arrived[j]));
            }
        }
    }

    @Test
    @DisplayName("the number of leaving cars should be correct if the leaving cars exist in garage")
    void leave_forExistingCars() {
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (int i = 0; i < departed.length; i++) {
            underTest.leave(departed[i]);
            assertEquals( arrived.length - i - 1, underTest.arrivedCars().size());
        }
    }

    @Test
    @DisplayName("the number of leaving cars should be correct if the leaving car do not exists in garage")
    void leave_forNonExistingCars() {
        for (Car car : arrived) {
            underTest.enter(car);
        }
        underTest.leave(notExistingCar);
        assertEquals( arrived.length, underTest.arrivedCars().size());
    }

    @Test
    @DisplayName("Enter returns a well dispatched values for locator")
    void enter_returnsAWellDispatchedValueForLocator() {
        List<Integer> places = new ArrayList<>();
        for (int i = 0; i < MAX; i++) {
            places.add(underTest.enter(arrived[1]));
            assertEquals(i+1,places.size());
        }
    }

    @Test
    @DisplayName("Arrived cars are correct")
    void arrivedCarsTest() {
        for (Car value : arrived) {
            underTest.enter(value);
        }
        List<Car> cars = underTest.arrivedCars();
        for (Car car : arrived) {

            assertTrue(cars.contains(car));
        }
    }

    @Test
    @DisplayName("Departed cars are correct")
    void departedCarsTest() {
        for (Car value : arrived) {
            underTest.enter(value);
        }
        for (int i = 0; i < arrived.length; i++) {
            underTest.leave(departed[i]);
        }
        List<Car> cars = underTest.departedCars();
        for (Car car : departed) {
            assertTrue(cars.contains(car));
        }
    }

    @Test
    @DisplayName("locator return -1 if garage is full ")
    void loacator_forFullGarageTest() {
        for (Car car : arrived) {
            underTest.enter(car);
        }
        assertEquals(-1, underTest.locator());
    }

    @Test
    @DisplayName("locator return the available Place ")
    void loacator_forNotFullGarageTest() {

            underTest.enter(arrived[0]);
            underTest.enter(arrived[1]);

        assertEquals(3, underTest.locator());
    }
    @Test
    @DisplayName("return true Place occupied ")
    void placeIsOccupiedAssertTrue_Test() {

        for (int i = 0; i < arrived.length; i++) {
            underTest.enter(arrived[i]);
            assertTrue(underTest.placeIsOccupied(i+1));
        }


    }
    @Test
    @DisplayName("return false Place not occupied ")
    void placeIsOccupiedAssertFalse_Test() {

        for (int i = 0; i < 3; i++) {
            assertFalse(underTest.placeIsOccupied(i+1));
        }



    }


    @Test
    @DisplayName("return Exeption if Place > max ")
    void placeIsOccupiedExeption_Test() {

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> underTest.placeIsOccupied (4));
    }

}