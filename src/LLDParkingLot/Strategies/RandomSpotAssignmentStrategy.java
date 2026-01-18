package LLDParkingLot.Strategies;

import LLDParkingLot.Models.Enums.ParkingSpotStatus;
import LLDParkingLot.Models.Enums.VehicleType;
import LLDParkingLot.Models.Gate;
import LLDParkingLot.Models.ParkingFloor;
import LLDParkingLot.Models.ParkingLot;
import LLDParkingLot.Models.ParkingSpot;
import LLDParkingLot.Repositories.ParkingLotRepository;

import java.util.Optional;

public class RandomSpotAssignmentStrategy implements SpotAssignmentStrategy{
    private ParkingLotRepository parkingLotRepository;

    public RandomSpotAssignmentStrategy(ParkingLotRepository parkingLotRepository) {
        this.parkingLotRepository = parkingLotRepository;
    }
    @Override
    public ParkingSpot assignSpot(Gate gate, VehicleType vehicleType) {
        Optional<ParkingLot> optionalParkingLot = parkingLotRepository.findByGateId(gate.getId());
        System.out.println("Inside RandomSpotAssgnmentStrategy gate id : "+ gate.getId());
        ParkingLot parkingLot = null;
        if (optionalParkingLot.isPresent()) {
            parkingLot = optionalParkingLot.get();
        } else {
            //TODO
            //throw ParkingLotNotFoundException.
        }

        for (ParkingFloor parkingFloor : parkingLot.getParkingFloors()) { // 5 to 10
            for (ParkingSpot parkingSpot : parkingFloor.getParkingSpots()) {
                if (parkingSpot.getParkingSpotStatus().equals(ParkingSpotStatus.EMPTY)
                        && parkingSpot.getVehicleTypes().contains(vehicleType)) {
                    return parkingSpot;
                }
            }
        }
        return null;
    }
    }

