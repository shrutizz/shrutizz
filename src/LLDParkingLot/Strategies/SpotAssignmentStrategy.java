package LLDParkingLot.Strategies;

import LLDParkingLot.Models.Enums.VehicleType;
import LLDParkingLot.Models.Gate;
import LLDParkingLot.Models.ParkingSpot;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(Gate gate, VehicleType vehicleType);
}
