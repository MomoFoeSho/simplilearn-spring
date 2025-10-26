package com.simplilearn.spring.di.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;



@Controller
public class ParametersController {     // DI: Dependency Injection

	
		@GetMapping("/parameters")   
		String handleParameters(@RequestParam String firstname, @RequestParam String lastname, Model model) {  // Model is an interface
			
			System.out.println("Parameters received: " + firstname + " " + lastname);   // print on console
			
			model.addAttribute("firstName", firstname);   // add data to model
			model.addAttribute("lastName", lastname);
			model.addAttribute("fullName", firstname + " " + lastname);
			model.addAttribute("currentTime", new java.util.Date());
			return "parameters";
		}
		
		@GetMapping("/parameters2")
		ModelAndView handleParameters2(@RequestParam String firstname, @RequestParam String lastname) {   // ModelAndView is a class
			System.out.println("Parameters received: " + firstname + " " + lastname);
			
			ModelAndView mv = new ModelAndView("parameters");
			mv.addObject("firstName", firstname);
			mv.addObject("lastName", lastname);
			mv.addObject("fullName", firstname + " " + lastname);
			mv.addObject("currentTime", new java.util.Date());
			
			return mv;
		}
		
		@GetMapping("/parameters3")
		ModelAndView handleParameters3(@RequestParam String firstname, @RequestParam String lastname) {
			System.out.println("Parameters received: " + firstname + " " + lastname);
			
			Map<String, Object> m = new HashMap<>();   // creating a map to hold key-value pairs
			m.put("firstName", firstname);
			m.put("lastName", lastname);
			m.put("fullName", firstname + " " + lastname);
			m.put("currentTime", new java.util.Date());
			
			return new ModelAndView("parameters", m);
		}
}
