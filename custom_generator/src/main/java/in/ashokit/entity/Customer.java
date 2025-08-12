package in.ashokit.entity;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {

	@Id
    @GeneratedValue(generator = "cust-id-generator")
    @GenericGenerator(name = "cust-id-generator", strategy = "in.ashokit.generator.CustomGenerator")
	private String id;
	private String name;
	private String email;
}
