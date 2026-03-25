package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Csecontroller {
	@GetMapping("/home")
	public String cserocks() {
		return "WELCOME TO ADITYA";
	}
	
	@GetMapping("/cse")
	public String cserocks1() {
		return "WELCOME TO Third YEAR CSE";
	}
	
}
