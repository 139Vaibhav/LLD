# Question - Design a Parking Lot System

## Step 1 - Clarify Requirement
- Is it a single level or multi level parking lot
- What kind of vehicles can it accomodate (eg. car, truck, bike)
- Do we have single entry/exit or multi-entry/exit
- Is the pricing strategy same for different vehicle types
- Should the syetem show the available parking spots

## Step 2 - Identify Actors
- Driver
    - Enters parking lot
    - Sees the availability
    - Issues ticket
    - Exits

- Admin
    - Adds/Removes parking spot
    - Adds/Removes parking levels
    - View parking availability

- Parking Operator 
    - Monitors entry and exit
    - Handle exceptional situations

## Functional Requirements
    - Vehicle can be able to enter the parking lot
    - The system should be able to isse the ticket and allot a parking spot
    - The system should be able to track when the vehicle entered
    - The system should calculate the parking fee
    - Admin should be able to add or delete parking lots and parking levels

### Non functional requirements
    - Extensible
    - Thread safe
    - Testable

### Out of scope
    - Advance reservations
    - Payment details

## Identify core entities (Most Important)

### Requirements - Potential Class
- Parkin Lot - ParkingLot
- Multiple Floors - ParkingFloor
- Parking Spot - ParkingSpot
- Different Vehilce types - VehicleType
- Differnt Vehicles - Vehicle
- Entry and Exit - EntryGate, ExitGate
- Parking Ticket - Ticket

VehicleType
- enum {CAR, BIKE, TRUCK}

Vehicle
- vehicleId
- vehicleType

ParkingSpot
- spotId
- vehicleType
- occupancy_status
- assignedVehicle

Ticket
- ticketId
- entryTime
- vehilceId
- parkingSpot
- entryTime
- exitTime

ParkingLot
- parkingFloors: List<Integer>
- ticket
- Parking allocation coordination

## Step 5 - Class Relationship diagram
- Show the relationships of different classes
- If you have time then draw the diagram or else just show the 1:1 or 1:n, etc relationships between classes

## Step 6 - Define APIs
- List down the methods that are classes
    - ParkingLot
        - parkVehicle(Vehicle)
        - etc
    - ParkingFloor
        - addParkingSpot(ParkingSpot)
        - removeParkingSpot(ParkingSpot)
        - findAvailableSpot(VehicleType)
    - ParkingSpot
        - canFit(Vehicle)
        - fillSpot(Vehicle)
        - releaseSpot(Vehicle)


### After this walk the interviewer through the flow

![App Screenshot](./screenshot.png)

## Step 7 - Implement the core classes

## Step 8: Extensibility, design patterns and edge cases