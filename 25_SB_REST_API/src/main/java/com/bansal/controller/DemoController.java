package com.bansal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

	@GetMapping("/india")
	public String getMsg() {
		String msg="Welcome to India";
		return msg;
	}
}
