package java_lld.Practice_Questions.Parking_Lot_System;

public class ParkingSpot {
    int id;
    SpotType spotType;
    boolean occupied;
    Vehicle vehicle;
    public ParkingSpot(int id, SpotType spotType){
        this.id=id;
        this.spotType=spotType;
        this.occupied=false;
        this.vehicle=null;
    }

    public int getId() {
        return id;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        if (this.occupied) {
            return false;
        }
        if (vehicle.vehicleType == VehicleType.BIKE && this.spotType == SpotType.BIKE) {
            return true;
        } else if (vehicle.vehicleType == VehicleType.CAR && this.spotType == SpotType.CAR) {
            return true;
        } else if (vehicle.vehicleType == VehicleType.TRUCK && this.spotType == SpotType.TRUCK) {
            return true;
        }
        return false;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.occupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
    }
}
