package com.simplilearn.spring.di.controller;

import java.math.BigDecimal;
import java.math.MathContext;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorContoller {

	@GetMapping("/calculator")
	String showCalculator() {
		System.out.println("Calculator Displayed");
		return "calculator";
	}
	
	@PostMapping("/calculator")
	String performCalculation(@RequestParam BigDecimal number1, 
								@RequestParam BigDecimal number2, 
								@RequestParam String operation, Model model) {
		
		System.out.println("Performing Calculation");
		
		BigDecimal result = switch (operation) {
			
			case "+" -> number1.add(number2);
			case "-" -> number1.subtract(number2);
			case "*" -> number1.multiply(number2);
			case "/" -> {
				if (number2.compareTo(BigDecimal.ZERO) == 0) {
					model.addAttribute("error", "Division by zero is not allowed.");
					yield null;
				} 
				
					else {
						yield number1.divide(number2, MathContext.DECIMAL128);
				}
			}
			default -> {
				model.addAttribute("error", "Invalid operation.");
				yield null;
			}
		};
	
		model.addAttribute("result", result);
		
		System.out.println("Result: " + result);
		
		return "calculator";
	
	}
}
