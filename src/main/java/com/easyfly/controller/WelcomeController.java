package com.easyfly.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class WelcomeController {
	
	@GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
	public String welcome() {
		log.info("home page called...");
		return "index";
//		String resp = new StringBuilder()
//		           .append("<h1>Welcome to easyfly </h1>")
//		           .append("<br>")
//		           .append("<h3>Test Application</h3>")
//		           .append("<a href='/swagger-ui/index.html'>Click here to test application</a>")
//		           .toString();
//		return new ResponseEntity<String>(resp, HttpStatus.OK);
	}
}
