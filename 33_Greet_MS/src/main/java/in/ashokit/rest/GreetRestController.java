package in.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.feign.WelcomeFeignClient;

@RestController
public class GreetRestController {
	
	@Autowired
	private WelcomeFeignClient welcomeFeignClient;
	
	/*
	 * interservice communication using RestTemplate
	@GetMapping("/greet")
	public String getGreetMsg() {
		String url="http://localhost:8080/welcome";
		String msg="Good morning to greet";
		
		RestTemplate rt = new RestTemplate();
		ResponseEntity<String> forEntity = rt.getForEntity(url, String.class);
		String body = forEntity.getBody();
		return msg+" "+body;
	}*/
	@GetMapping("/greet")
	public String getGreetMsg() {
		
		String msg="Good morning to greet";
		String welcomeMsg=welcomeFeignClient.invokeWelcomeMsg();
		return msg+" "+welcomeMsg;
	}
}
