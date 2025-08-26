package de.hbrs.parkhaus.view;

import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigImpl;
import de.hbrs.parkhaus.controller.GarageControllerImpl;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarImpl;
import de.hbrs.parkhaus.dto.GarageImpl;
import de.hbrs.parkhaus.dto.TicketImp;
import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;
import de.hbrs.parkhaus.service.GarageService;
import de.hbrs.parkhaus.service.GarageServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.WeekFields;
import java.util.Locale;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class MVCTest {

    private static final int MAX = 3;
    private static final String color = "#012345";
    private static final ClientCategory clientCategory = ClientCategory.getInstance("Any");
    private static final VehicleType vehicleType = VehicleType.getInstance("PKW");
    private static final String license = "license123";
    GarageImpl garage;
    GarageControllerImpl garageController;
    private static final LocalDateTime now = LocalDateTime.now();
    GarageService garageService;

    GainStatView weeklyGainStatView;
    GainStatView dailyGainStatView;
    ActualCostsStatView actualCostsStatView;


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
        GarageConfig config = new GarageConfigImpl(MAX, 0,0,0,0);
        garageService= new GarageServiceImpl(garage, config);
        garageController=new GarageControllerImpl(garageService);
        weeklyGainStatView=new WeeklyGainStatView();
        dailyGainStatView=new DailyGainStatView();
        actualCostsStatView=new ActualCostsStatView();
        weeklyGainStatView.subscribe(garageController);
        dailyGainStatView.subscribe(garageController);
        actualCostsStatView.subscribe(garageController);
    }


    @Test
    @DisplayName("the Sum of WeeklyGain of leaving cars should be correct")
    void WeeklyGainTest() {

        for (Car car : arrived) {
            garageController.enter(car);
        }
        assertEquals(0D,weeklyGainStatView.gain);
        double sum=0;
        for (Car car : departed) {
            if (inThisWeek(Objects.requireNonNull(car.end())))
              sum+=car.price();
            garageController.leave(car);
            assertEquals(String.valueOf(sum),weeklyGainStatView.value());
        }

    }

    @Test
    @DisplayName("the Sum of DailylyGain of leaving cars should be correct")
    void DailyGainTest() {

        for (Car car : arrived) {
            garageController.enter(car);
        }
        assertEquals(String.valueOf(0.0), dailyGainStatView.value());
        double sum = 0;
        for (Car car : departed) {
            if (inThisDay(Objects.requireNonNull(car.end())))
                sum += car.price();
            garageController.leave(car);
            assertEquals(String.valueOf(sum) , dailyGainStatView.value());
        }
    }
    @Test
    @DisplayName(" ActualCosts should be correct")
    void ActualCostsTest() {
        //Todo


    }
    private boolean inThisWeek(LocalDateTime date){

        LocalDate monday = LocalDate.now().with(WeekFields.of(Locale.GERMANY).dayOfWeek(), 1L);
        LocalDate sunday = monday.plusDays(7);
        return date.toLocalDate().compareTo(monday) >= 0 & date.toLocalDate().compareTo(sunday) <= 0;
    }
   private boolean inThisDay(LocalDateTime date){

        LocalDate today = LocalDate.now();
        return (today.compareTo(date.toLocalDate()) == 0);
    }
}