package com.easyfly.controller;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class WelcomeController {
	
	@Autowired
	private ServletWebServerApplicationContext server;
	
	@GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
	public String welcome() {
		log.info("home page called...");
		return "index";
	}
	@GetMapping(value = "/node_details", produces = MediaType.TEXT_PLAIN_VALUE)
	@ResponseBody
	public String nodeDetails() {
		String ip = null;
		String hostName = null;
		int port = 0;
		try {
			ip = InetAddress.getLocalHost().getHostAddress();
			hostName = InetAddress.getLocalHost().getHostName();
			port = server.getWebServer().getPort();
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
		return "Welcome to easyfly. Application v1 running on Ip: " + ip + "  hostname: "+ hostName + "   port: "+ port;
	}
}
