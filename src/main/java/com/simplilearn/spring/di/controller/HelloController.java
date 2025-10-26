package com.simplilearn.spring.di.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
	
	@GetMapping("/hello")
	@ResponseBody String sayHello() {
		return "Hello, Welcome to Simplilearn Spring Framework Training!";
	}
	
	@GetMapping("/hello/html")
	@ResponseBody String sayHelloHTML() {
		
		return "<html>" +
		"<body>" +
		"<h1>Hello, Controller!</h1>" +
		"<p>This is a simple Spring MVC.</p>" +
		"<p> Current Time: " + new java.util.Date() + "</p>" +
		"</body>" +
		"</html>";
		
		
	}

}
