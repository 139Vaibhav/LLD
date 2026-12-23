package java_lld.Practice_Questions.Parking_Lot_System;

public abstract class Vehicle {
    String vehicleNumber;
    VehicleType vehicleType;

    Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }
}
