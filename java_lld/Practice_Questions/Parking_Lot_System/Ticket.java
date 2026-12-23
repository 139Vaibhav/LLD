package java_lld.Practice_Questions.Parking_Lot_System;

import java.time.LocalDateTime;

public class Ticket {
    int id;
    Vehicle vehicle;
    ParkingSpot parkingSpot;
    LocalDateTime entryTime;
    static int ticketCounter = 0;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.id = ++ticketCounter;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
    }

}
