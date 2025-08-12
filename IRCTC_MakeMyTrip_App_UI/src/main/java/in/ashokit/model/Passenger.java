package in.ashokit.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Passenger {

	private String name;
    private String email;
    private String source;
    private String destination;
    private LocalDate dateOfJourney;
    private Long trainNo;
}
