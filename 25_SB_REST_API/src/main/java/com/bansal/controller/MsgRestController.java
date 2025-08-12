package com.bansal.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {

	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String msg="Welcome to REST Api";
		return msg;
	}
	
	@GetMapping("/greet")
	public ResponseEntity<String> getMsg(){
		String msg="Good morning";
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
}
