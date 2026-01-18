package LLDParkingLot.Repositories;

import LLDParkingLot.Models.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {
    private Map<Long, Ticket> ticketMap = new HashMap<>();
    private Long ticketId = 1L;

    public Ticket save(Ticket ticket) {
        ticketId++;
        ticket.setId(ticketId); ticket.setNumber(ticketId.toString());
        ticketMap.put(ticketId, ticket);
        return ticket;
    }
}
