package LLDParkingLot;

import LLDParkingLot.Controllers.TicketController;
import LLDParkingLot.DTOs.IssueTicketRequestDTO;
import LLDParkingLot.DTOs.IssueTicketResponseDTO;
import LLDParkingLot.DTOs.ResponseStatus;
import LLDParkingLot.Models.Enums.VehicleType;
import LLDParkingLot.Models.Ticket;
import LLDParkingLot.Repositories.GateRepository;
import LLDParkingLot.Repositories.ParkingLotRepository;
import LLDParkingLot.Repositories.TicketRepository;
import LLDParkingLot.Repositories.VehicleRepository;
import LLDParkingLot.Services.TicketService;

public class Client {

    public static void main(String[] args) {
        System.out.println("Hello world!");
        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        TicketRepository ticketRepository = new TicketRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        TicketService ticketService = new TicketService(gateRepository,
                vehicleRepository, ticketRepository,
                parkingLotRepository
                );

        TicketController ticketController = new TicketController(ticketService);

        IssueTicketRequestDTO requestDto = new IssueTicketRequestDTO();
        requestDto.setGateId(123L);
        requestDto.setVehicleName("HR16X1234");
        requestDto.setOwnerName("Deepak");
        requestDto.setVehicleType(VehicleType.SUV);


        //TODO : Enter some random data in the maps and check if we are able to create a ticket object or not.

        Ticket ticket = null;
        IssueTicketResponseDTO responseDto = ticketController.getTicket(requestDto);
        if (responseDto.getResponseStatus().equals(ResponseStatus.SUCCESS)) {
            ticket = responseDto.getTicket();
        } else {
            System.out.println("Issue Ticket method failed for some reason.");
        }
    }
}
