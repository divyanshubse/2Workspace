package in.ashokit.controller;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.bindings.ExInfo;

@RestController
public class MsgRestController {

	@GetMapping("/greet")
	public String getGreet() {
		String msg="Good morning";
		return msg;			
	}
	
	@GetMapping("/welcome")
	public String getMsg() {
		String msg="Welcome to REST API";
		int i=10/0;
		return msg;			
	}
	
//	@ExceptionHandler(value=Exception.class)
//	public ResponseEntity<ExInfo> handleException(Exception e){
//		String msg=e.getMessage();
//		ExInfo ex = new ExInfo();
//		ex.setExCode("EX767676");
//		ex.setExMsg("/ by zero");
//		ex.setExDate(LocalDate.now());
//		return new ResponseEntity<ExInfo>(ex, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
}
