package LLDParkingLot.Repositories;

import LLDParkingLot.Models.*;
import LLDParkingLot.Models.Enums.GateStatus;
import LLDParkingLot.Models.Enums.GateType;
import LLDParkingLot.Models.Enums.ParkingSpotStatus;
import LLDParkingLot.Models.Enums.VehicleType;

import java.util.*;

public class ParkingLotRepository {
    private Map<Long, ParkingLot> parkingLotMap = new HashMap<>(); // Map between gateId and ParkingLot
GateRepository gateRepository = new GateRepository();
    public Optional<ParkingLot> findByGateId(Long id) {
        System.out.println("Inside ParkingLotRepository, gate id: "+id);
        List<Gate> gates = new ArrayList<>();
        //Gate gate = new Gate();
        Operator operator = new Operator(); operator.setName("Ashok"); operator.setEmpId(1001);
        Gate gate = gateRepository.findGateById(id).get(); gates.add(gate);
       // gate.setGateStatus(GateStatus.OPERATING);
        //gate.setGateType(GateType.ENTRY_GATE);
        //gate.setCurrentOperator(operator);
        // gates.add(gate);

        ParkingLot parkingLot = new ParkingLot();
        List<VehicleType> vehicleTypesList = new ArrayList<>();  vehicleTypesList.add(VehicleType.SUV); vehicleTypesList.add(VehicleType.HATCHBACK);

        ParkingSpot parkingSpot1 = new ParkingSpot(); parkingSpot1.setSpotNumber(1); parkingSpot1.setVehicleTypes(vehicleTypesList);
        parkingSpot1.setParkingSpotStatus(ParkingSpotStatus.FILLED);
        ParkingSpot parkingSpot2 = new ParkingSpot(); parkingSpot2.setSpotNumber(2); parkingSpot2.setVehicleTypes(vehicleTypesList);
        parkingSpot2.setParkingSpotStatus(ParkingSpotStatus.EMPTY);
        List<ParkingSpot> parkingSpotList = new ArrayList<>(50); parkingSpotList.add(parkingSpot1);
        parkingSpotList.add(parkingSpot2);

        List<ParkingFloor> parkingFloors = new ArrayList<>(10);
        ParkingFloor parkingFloor1 = new ParkingFloor(); parkingFloor1.setFloorNumber(1); parkingFloor1.setParkingSpots(parkingSpotList);
        parkingFloors.add(parkingFloor1);
        parkingLot.setGates(gates); parkingLot.setParkingFloors(parkingFloors);
        parkingLotMap.put(123L,parkingLot);

        if (parkingLotMap.containsKey(id)) {
            return Optional.of(parkingLotMap.get(id));
        }
        return Optional.empty();
    }
}
