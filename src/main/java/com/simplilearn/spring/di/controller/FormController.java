package com.simplilearn.spring.di.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class FormController {

	@GetMapping("/user/form")
	String displayForm() {
		System.out.println("Form Displayed");
		return "form";
	}
	
	@PostMapping("/submitForm")
	String displayTable(HttpServletRequest request, Model model) {
		
		System.out.println("Form Submitted");
		
		String firstName = request.getParameter("firstname");
		String lastName = request.getParameter("lastname");
		String email = request.getParameter("email");
		String dob = request.getParameter("dob");
		
		model.addAttribute("firstName", firstName);
		model.addAttribute("lastName", lastName);
		model.addAttribute("email", email);
		model.addAttribute("dob", dob);
		
		return "table";
	
	}
}
