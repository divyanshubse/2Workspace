package in.ashokit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {

	@Value("${msg}")
	private String msg;
	
	@GetMapping("/msg")
	public String getMsg() {
		return msg;
	}
}
