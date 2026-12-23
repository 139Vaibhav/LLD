package java_lld.Practice_Questions.Parking_Lot_System;
import java.util.*;

public class Level {
    int floorNumber;
    List<ParkingSpot> parkingSpots;

    public Level(int floorNumber) {
        this.floorNumber = floorNumber;
        this.parkingSpots = new ArrayList<>();
    }

    public Level(int floorNumber, List<ParkingSpot> parkingSpots) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot getAvailableSpot(Vehicle vehicle) {
        System.out.println("Vehicle Type: " + vehicle.vehicleType);
        for(ParkingSpot parkingSpot: parkingSpots) {
            if(parkingSpot.canFitVehicle(vehicle)) {
                return parkingSpot;
            }
        }
        return null;
    }

    public void addSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    public void removeSpot(ParkingSpot parkingSpot) {
        parkingSpots.remove(parkingSpot);
    }

    public void parkVehicle(Vehicle vehicle) {
        ParkingSpot availableSpot = getAvailableSpot(vehicle);
        if (availableSpot != null) {
            availableSpot.assignVehicle(vehicle);
        } else {
            System.out.println("No available spot for vehicle type: " + vehicle.vehicleType);
        }
    }
}
