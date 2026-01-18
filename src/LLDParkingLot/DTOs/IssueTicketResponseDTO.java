package LLDParkingLot.DTOs;

import LLDParkingLot.Models.*;

import java.util.Date;

public class IssueTicketResponseDTO {
    Ticket ticket;

    public ResponseStatus getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(ResponseStatus responseStatus) {
        this.responseStatus = responseStatus;
    }

    ResponseStatus responseStatus;


    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
