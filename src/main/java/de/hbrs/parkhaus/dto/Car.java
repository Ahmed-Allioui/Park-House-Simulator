package de.hbrs.parkhaus.dto;

import de.hbrs.parkhaus.Multiton.ClientCategory;
import de.hbrs.parkhaus.Multiton.VehicleType;

import java.time.LocalDateTime;

public interface Car {

   /**
    * @return the id of the car
    */
   CarId id();

   /**
    * @return the car number
    */
   int nr();

   /**
    * @return the time when the car enters the garage
    */
   LocalDateTime begin();

   /**
    * @return the time when the car leaves the garage
    */
   LocalDateTime end();

   /**
    * @return how much time the car stayed at the garage
    */
   int duration();

   /**
    * @return how much money does the car need to pay
    */
   double price();

   /**
    * @return the ticket of the car
    */
   Ticket ticket();

   /**
    * @return the color of the car
    */
   String color();

   /**
    * @return the place number of the car
    */
   int place();

   /**
    * @return the client category
    */
   ClientCategory clientCategory();

   /**
    * @return the vehicle type
    */
   VehicleType vehicleType();

   /**
    * @return the license plate of the car
    */
   String license();

   /**
    * @param place is the place number of the car to be set
    */
   void setPlace(int place);
}