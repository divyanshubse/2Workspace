package in.ashokit.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Ticket {

	private Integer ticketId;
    private String passengerName;
    private String source;
    private String destination;
    private LocalDate dateOfJourney;
    private Long trainNo;
    private String ticketStatus;
}
