package in.ashokit.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Passenger {

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private Integer pid;
	private String name;
	private String email;
	
	@Column(name="`from`")
	private String source;
	
	@Column(name="`to`")
	private String dest;
	
	private LocalDate doj;
	private Long trainNum;
}
