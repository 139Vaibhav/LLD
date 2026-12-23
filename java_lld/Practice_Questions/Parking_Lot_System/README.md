# Problem Statement
Design and implement a parking lot management system that supports parking and unparking of vehicles, parking ticket generation, fee calculation, and management of multiple floors and spot types

# Functional Requirements
- Parking lot has levels
- Each level has parking spots
- Spots support vehicle types (assumption - the vehicle can be parked only on their respective spots)
- Differnt types of vehicles - (Small, Medium, Big)
- Vehicle enters - System finds the first available spot - assigns it - generates a ticket
- Vehicle exits - System frees the spot
- Show number of available spots at any given time

# Out of scope
- Multiple entry/exit gates
- Payment/fees collection

# Core Entities
- ParkingLot
- Level
- ParkingSpot
- Vehicle
- VehicleType
- Ticket
- SpotType
- ParkingSpotManager

# Entities relationship
- ParkingLot : Level (1:n)
- Level : ParkingSpot (1:n)
- ParkingSpot : Vehicle (1:1)
- ParkingSpot : SpotType (1:1)
- Ticket : ParkingSpot (1:1)
- Vehicle : VehicleType (1:1)

# Class Diagram

ParkingLot
- levels : List<Level>
+ addLevel(Level)
+ findSpot()

parkingSpot
- spotId: int
- spotType: enum
- occupied: boolean
+ isFree(): boolean
+ canFitVehicle(Vehicle): boolean
+ assignVehicle(Vehicle)
+ removeVehicle()