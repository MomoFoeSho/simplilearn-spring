package com.simplilearn.spring.di.with_di;

import org.springframework.stereotype.Component;

interface Document {
	void print();
}

@Component
class Invoice implements Document {
	
	@Override
	public void print() {
		System.out.println("Printing Invoice");
	}
	
}

@Component
class Quote implements Document {
	
	@Override
	public void print() {
		System.out.println("Printing Quote");
	}
	
}

@Component
class Order implements Document {
	
	@Override
	public void print() {
		System.out.println("Printing Order");
	}
	
}


// Open/Closed Principle - OCP - SOLID Principle - Software entities (classes, modules, functions, etc.) should be open for extension, but closed for modification.

@Component
class Printer {
	
	Document doc; // loosely coupled

	Printer(){ // default constructor
		
	}
	
	Printer(Document doc){ // constructor injection
		this.doc = doc;
	}
	
	void setDocument(Document doc) { // dependency injection
		
		this.doc = doc;
	}
	
		void print() {
			doc.print();
		}

	
}


public class WithDependencyInjection {

	public static void main(String[] args) {
		
		
		// Spring IoC Container - Inversion of Control Container
		Printer printer = new Printer();
		
		Invoice invoice =  new Invoice();
		
		printer.setDocument(invoice); // injecting dependency
		printer.print();
		
		Quote quote =  new Quote();
		
		printer.setDocument(quote); // injecting dependency
		printer.print();
		
		Order order =  new Order();
		
		printer.setDocument(order); // injecting dependency
		printer.print();
		

	}
	
}
