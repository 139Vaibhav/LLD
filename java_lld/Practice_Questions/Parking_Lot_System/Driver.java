package java_lld.Practice_Questions.Parking_Lot_System;

public class Driver {
    public static void main(String[] args) throws Exception {
        ParkingLot parkingLot = new ParkingLot();
        Level level1 = new Level(1);

        level1.addSpot(new ParkingSpot(1, SpotType.CAR));
        level1.addSpot(new ParkingSpot(2, SpotType.BIKE));
        level1.addSpot(new ParkingSpot(3, SpotType.TRUCK));

        parkingLot.addLevel(level1);

        // Testing - Create Vehicles
        Vehicle car1 = new Car("CAR123");
        Vehicle bike1 = new Bike("BIKE123");
        Vehicle truck1 = new Truck("TRUCK123");
        Vehicle car2 = new Car("CAR456");

        // Testing - Park Vehicles
        System.out.println("=========PARKING VEHICLE========="); // Should succeed
        Ticket t1 = parkingLot.parkVehicle(car1);
        System.out.println("Ticket for Car: " + t1.vehicle.vehicleNumber + ", Spot ID: " + t1.parkingSpot.getId());

        Ticket t2 = parkingLot.parkVehicle(bike1);
        System.out.println("Ticket for Bike: " + t2.vehicle.vehicleNumber + ", Spot ID: " + t2.parkingSpot.getId());

        Ticket t3 = parkingLot.parkVehicle(car2);
        System.out.println("Ticket for Car: " + t3.vehicle.vehicleNumber + ", Spot ID: " + t3.parkingSpot.getId());
    }
}
