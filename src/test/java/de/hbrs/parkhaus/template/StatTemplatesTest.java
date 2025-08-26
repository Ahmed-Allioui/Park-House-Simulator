package de.hbrs.parkhaus.template;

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
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class StatTemplatesTest {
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
    GarageService garageService;
    Garage garage;
    @BeforeEach
    void setUp() {
         garage = new GarageImpl();
         GarageConfig config = new GarageConfigImpl(MAX, 0,0,0,0);
         garageService = new GarageServiceImpl(garage, config);
        for (Car car : arrived) {
            garageService.enter(car);
        }
        for (Car car : departed) {
            garageService.leave(car);
        }

    }


    @Test
    @DisplayName("SUM_PRICE should be correct")

    void testSUM_PRICE() {
        double sum= Arrays.stream(departed)
                .map(Car::price)
                .reduce(Double::sum)
                .orElse(0.0d);
        //12692
        assertEquals(sum,StatTemplates.SUM_PRICE.calculate(garageService));

    }
    @Test
    @DisplayName("MIN_PRICE should be correct")

    void testMIN_PRICE() {
        double min= Arrays.stream(departed)
                .map(Car::price)
                .reduce(Double::min)
                .orElse(0.0d);
        //569D

        assertEquals(min,StatTemplates.MIN_PRICE.calculate(garageService));
    }
    @Test
    @DisplayName("MAX_PRICE should be correct")

    void testMAX_PRICE() {

        double max= Arrays.stream(departed)
                .map(Car::price)
                .reduce(Double::max)
                .orElse(0.0d);

        //9433D
        assertEquals(max,StatTemplates.MAX_PRICE.calculate(garageService));
    }
    @Test
    @DisplayName("AVG_PRICE should be correct")

    void testAVG_PRICE() {
        double avg= Arrays.stream(departed)
                .mapToDouble(Car::price)
                .average()
                .orElse(0.0d);

        assertEquals(avg,StatTemplates.AVG_PRICE.calculate(garageService));
    }
    @Test
    @DisplayName(" testAVG_TIME should be correct")

    void testAVG_TIME() {
        double avg_time= Arrays.stream(departed)
                .mapToDouble(Car::duration)
                .average()
                .orElse(0.0d);

        assertEquals(avg_time,StatTemplates.AVG_TIME.calculate(garageService));
    }


}