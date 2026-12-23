package java_lld.Practice_Questions.Parking_Lot_System;
import java.util.*;

public class ParkingLot {
    List<Level> levels = new ArrayList<>();

    public void addLevel(Level level) {
        levels.add(level);
    }

    public void removeLevel(Level level) {
        levels.remove(level);
    }

    public void freeSpot(ParkingSpot parkingSpot) {
        parkingSpot.removeVehicle();
    }

    public void unParkVehicle(Ticket ticket) {
        ParkingSpot parkingSpot = ticket.parkingSpot;
        freeSpot(parkingSpot);
    }

    public ParkingSpot findParkingSpot(Vehicle vehicle) {
        for(Level level: levels) {
            ParkingSpot availableSpot = level.getAvailableSpot(vehicle);
            if(availableSpot != null) {
                return availableSpot;
            }
        }
        return null;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot availableSpot = findParkingSpot(vehicle);
        availableSpot.assignVehicle(vehicle);
        return new Ticket(vehicle, availableSpot);
    }
}
