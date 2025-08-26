package de.hbrs.parkhaus.adapter;

import de.hbrs.parkhaus.dto.TicketImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

class CarAdapterTest {

    CarAdapter underTest;
    String[][] bunchofparams = {
            {"enter","3","1654422017513","_","_","a38cb6eb2a8ffcab87bb8661090d7adf","#0e079e","6","Frau","PKW","SU-Q 3"},
            {"enter","11","1654422017899","_","_","8601af17ffd7fb356fc2f90d6581f03e","#a1d36c","3","Frau","PKW","SU-V 2"},
            {"enter","13","1654422018500","_","_","ee07f432f9afe0806311db61da5ac896","#438fa9","9","Frau","SUV","SU-C 1"},
            {"leave","13","1654422016308","1390","2780","dc68e45d5782e59e819a3ff0dd4f53a7","#438fa9","9","Frau","SUV","SU-C 1"},
            {"leave","11","1654422017899","200","200","8601af17ffd7fb356fc2f90d6581f03e","#a1d36c","3","Frau","PKW","SU-V 2"},
            {"leave","3","1654422017513","786","786","a38cb6eb2a8ffcab87bb8661090d7adf","#0e079e","6","Frau","PKW","SU-Q 3"},
            {"enter","6","1654422014507","_","_","0e16361ae8f67a8550d55833a19276b7","#16c60b","10","Frau","SUV","SU-G 15"}};

    @Test
    @DisplayName("Test for the nr() method")
    void nrTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            assertEquals(Integer.parseInt(a[1]),underTest.nr());
        }
    }
    @Test
    @DisplayName("Test to get time of begin")
    void beginTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            assertEquals( Instant.ofEpochMilli(Long.parseLong(a[2]))
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime(),underTest.begin());
        }
    }
    @Test
    @DisplayName("Test to get the Duration")
    void durationTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            if(a[0].equals("enter")) assertEquals(0,underTest.duration());
            if(a[0].equals("leave")) assertEquals(Integer.parseInt(a[3]),underTest.duration());
        }
    }
    @Test
    @DisplayName("Test for Price")
    void priceTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            if(a[0].equals("enter")) assertEquals(0,underTest.price());
            if(a[0].equals("leave")) assertEquals(Integer.parseInt(a[4])/100.0d,underTest.price());
        }
    }
    @Test
    @DisplayName("Test for Ticket")
    void ticketTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            assertEquals(new TicketImp(a[5]),underTest.ticket());
        }
    }
    @Test
    @DisplayName("Test for Place")
    void placeTest(){
        for(String[] a: bunchofparams ){
            underTest = new CarAdapter(a);
            assertEquals(Integer.parseInt(a[7]),underTest.place());
        }
    }




}