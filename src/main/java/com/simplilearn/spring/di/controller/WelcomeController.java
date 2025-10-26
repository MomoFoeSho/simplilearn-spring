package com.simplilearn.spring.di.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {

	@GetMapping("/welcome")
	String sayWelcome() {
		System.out.println("Welcome to Spring MVX");
		return "welcome";
	}
}
