package in.ashokit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgController {

	@GetMapping("/welocme")
	public String getMessage() {
		String msg="Welcome to RESTApi";
		int i=10/0;
		return msg;
	}
	
	@ExceptionHandler(value=Exception.class)
	public ResponseEntity<String> handleException(Exception e){
		String message=e.getMessage();
		return new ResponseEntity<String>(message, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
