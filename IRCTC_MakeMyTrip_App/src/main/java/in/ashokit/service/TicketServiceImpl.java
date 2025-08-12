package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Passenger;
import in.ashokit.entity.Ticket;
import in.ashokit.repo.TicketRepo;

@Service
public class TicketServiceImpl implements TicketService {

	@Autowired
	private TicketRepo ticketRepo;
	
	@Override
	public Ticket bookTicket(Passenger passenger) {
		Ticket ticket = new Ticket();
		ticket.setPassengerName(passenger.getName());
		ticket.setSource(passenger.getSource());
		ticket.setDestination(passenger.getDest());
		ticket.setDateOfJourney(passenger.getDoj());
		ticket.setTrainNo(passenger.getTrainNum());
		ticket.setTicketStatus("CONFIRMED");
		Ticket saveTicket = ticketRepo.save(ticket);
		return saveTicket;
	}
	
	@Override
	public List<Ticket> getAllTickets() {
		List<Ticket> allTicket = ticketRepo.findAll();
		return allTicket;
	}

}
