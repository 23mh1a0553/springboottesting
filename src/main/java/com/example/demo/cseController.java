package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class cseController {
	@GetMapping("/home")
	public String disk() {
		return "WELcome to cse jenkins";
	}
	@GetMapping("/ydpsir")
	public String disk1() {
		return "WELcome to cse jenkins rocks";
	}
}
