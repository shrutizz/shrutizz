package LLDParkingLot.Services;

import LLDParkingLot.exceptions.GateNotFoundException;
import LLDParkingLot.Models.*;
import LLDParkingLot.Models.Enums.SpotAssignmentStrategyType;
import LLDParkingLot.Models.Enums.VehicleType;
import LLDParkingLot.Repositories.GateRepository;
import LLDParkingLot.Repositories.ParkingLotRepository;
import LLDParkingLot.Repositories.TicketRepository;
import LLDParkingLot.Repositories.VehicleRepository;
import LLDParkingLot.Strategies.SpotAssignmentStrategy;
import LLDParkingLot.factories.SpotAssignmentStrategyFactory;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private VehicleRepository vehicleRepository;
    private GateRepository gateRepository;
    private TicketRepository ticketRepository;
    private ParkingLotRepository parkingLotRepository;

    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository, TicketRepository ticketRepository, ParkingLotRepository parkingLotRepository) {
        this.gateRepository = gateRepository;
        this.ticketRepository = ticketRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.vehicleRepository = vehicleRepository;
    }


    public Ticket issueTicket(Long gateId, String ownerName, VehicleType vehicleType, String vehicleNumber) throws GateNotFoundException{

        Gate gate = null;
        Operator operator = null; Vehicle vehicle = null;
      Optional<Gate> optionalGate =  gateRepository.findGateById(gateId);
      if(optionalGate.isPresent()){
          gate = optionalGate.get();
      }
      else {
          throw new GateNotFoundException("Invalid gate number");
      }

      operator = gate.getCurrentOperator();
     Optional<Vehicle> optionalVehicle = vehicleRepository.findVehicleByNumber(vehicleNumber);
     if(optionalVehicle.isPresent()){
         vehicle = optionalVehicle.get();
     }
     else{
         vehicle = new Vehicle();
         vehicle.setVehicleNumber(vehicleNumber);
         vehicle.setVehicleType(vehicleType);
         vehicle.setOwnerName(ownerName);
     }

        SpotAssignmentStrategy spotAssignmentStrategy = SpotAssignmentStrategyFactory.getSpotAssignmentStrategy(SpotAssignmentStrategyType.RANDOM, parkingLotRepository);
        ParkingSpot parkingSpot =  spotAssignmentStrategy.assignSpot(gate, vehicleType);


      Ticket ticket = new Ticket();
      ticket.setEntryTime(new Date());
      ticket.setGeneratedBy(operator);
      ticket.setVehicle(vehicle);
      ticket.setGeneratedAt(gate);
      ticket.setParkingSpot(parkingSpot);
      ticket  = ticketRepository.save(ticket);
      ticket.setNumber(ticket.getNumber());
        System.out.println("Spot: "+ ticket.getParkingSpot().getSpotNumber() + " assigned with ticket number: "+ ticket.getNumber()+ " to :"+ ownerName);
        return ticket;

    }
}
