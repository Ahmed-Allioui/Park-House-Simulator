package de.hbrs.parkhaus.service;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.dto.*;
import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StatGarageServiceImplTest {

    private StatGarageService underTest;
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

    @BeforeEach
    void setUp() {
        Garage garage = new GarageImpl();
        GarageConfig config = new GarageConfigImpl(MAX, 0,0,0,0);
        underTest = new StatGarageServiceImpl(garage, config);
    }

    @Test
    @DisplayName("the sum of paid amount for a an non empty garage should be correct")
    void sumPrice_forNonEmptyGarage_shouldBeCorrect() {
        double sum = 0.0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
            sum += car.price();
            assertEquals(sum, underTest.sumPrice());
        }
    }

    @Test
    @DisplayName("the sum of paid amount for a an empty garage should be 0")
    void sumPrice_forEmptyGarage_shouldBeNull() {
        assertEquals(0, underTest.sumPrice());
    }

    @Test
    @DisplayName("the minimum of the paid amount for a an empty garage should be 0")
    void minPrice_forEmptyGarage_shouldBeNull() {
        assertEquals(0, underTest.minPrice());
    }

    @Test
    @DisplayName("the minimum of the paid amount for a an non empty garage should be correct")
    void minPrice_forNonEmptyGarage_shouldBeCorrect() {
        double min = 0.0;
        double price;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
            price = car.price();
            min = min == 0.0 | price == 0.0 ? price : Math.min(min, price);
            assertEquals(min, underTest.minPrice());
        }
    }

    @Test
    @DisplayName("the maximum of the paid amount for a an empty garage should be 0")
    void maxPrice_forEmptyGarage_shouldBeNull() {
        assertEquals(0, underTest.maxPrice());
    }

    @Test
    @DisplayName("the maximum of the paid amount for a an non empty garage should be correct")
    void maxPrice_forNonEmptyGarage_shouldBeCorrect() {
        double max = 0.0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
            max = Math.max(max, car.price());
            assertEquals(max, underTest.maxPrice());
        }
    }

    @Test
    @DisplayName("the average paid price for a an empty garage should be 0")
    void avgPrice_forEmptyGarage_shouldBeNull() {
        assertEquals(0, underTest.avgPrice());
    }

    @Test
    @DisplayName("the average paid price for a an non empty garage should be correct")
    void avgPrice_forNonEmptyGarage_shouldBeCorrect() {
        double avg = 0.0;
        int n = 0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
            n++;
            avg = (avg * (n - 1) + car.price()) / n ;
            assertEquals(avg, underTest.avgPrice());
        }
    }

    @Test
    @DisplayName("the average parking time for a an empty garage should be 0")
    void avgTime_forEmptyGarage_shouldBeNull() {
        assertEquals(0, underTest.avgTime());
    }

    @Test
    @DisplayName("the average parking time for a an non empty garage should be correct")
    void avgTime_forNonEmptyGarage_shouldBeCorrect() {
        double avg = 0.0, duration = 0.0;
        int n = 0;
        for (Car car : arrived) {
            underTest.enter(car);
        }
        for (Car car : departed) {
            underTest.leave(car);
            n++;
            avg = (avg * (n - 1) + car.duration()) / n ;
            assertEquals(avg, underTest.avgTime());
        }
    }
}