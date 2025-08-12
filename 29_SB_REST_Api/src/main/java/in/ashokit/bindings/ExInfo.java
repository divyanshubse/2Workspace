package in.ashokit.bindings;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ExInfo {

	private String exCode;
	private String exMsg;
	private LocalDate exDate;
}
