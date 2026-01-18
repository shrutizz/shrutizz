package LLDParkingLot.Controllers;

import LLDParkingLot.DTOs.IssueTicketRequestDTO;
import LLDParkingLot.DTOs.IssueTicketResponseDTO;
import LLDParkingLot.DTOs.ResponseStatus;
import LLDParkingLot.Models.Ticket;
import LLDParkingLot.Services.TicketService;
import LLDParkingLot.exceptions.GateNotFoundException;

public class TicketController {

    TicketService ticketService;

    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDTO getTicket(IssueTicketRequestDTO issueTicketRequestDTO){

        IssueTicketResponseDTO issueTicketResponseDTO = new IssueTicketResponseDTO();
        try {
            Ticket ticket =  ticketService.issueTicket(issueTicketRequestDTO.getGateId(), issueTicketRequestDTO.getOwnerName(), issueTicketRequestDTO.getVehicleType(), issueTicketRequestDTO.getVehicleName());
            issueTicketResponseDTO.setTicket(ticket);
            issueTicketResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            issueTicketResponseDTO.setResponseStatus(ResponseStatus.FAIL);
        }

        return issueTicketResponseDTO;

    }

}
