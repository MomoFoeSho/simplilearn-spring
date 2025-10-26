package com.simplilearn.spring.di.without_di;




class Invoice {
	

	void print() {
		System.out.println("Printing Invoice");
	}
	
}

class Quote {
	
	
	void print() {
		System.out.println("Printing Quote");
	}
	
}


class Order {
	
	
	void print() {
		System.out.println("Printing Order");
	}
	
}

class Printer {
	
	Invoice invoice = new Invoice(); // tightly coupled
	
	Quote quote = new Quote();
	
	Order order = new Order();
	
	void printInvoice() {
		invoice.print();
	}
	
	void printQuote() {
		quote.print();
	}
	
	void printOrder() {
		order.print();
	}
	
}


public class WithoutDependencyInjection {

	public static void main(String[] args) {
		
		Printer printer = new Printer();
		printer.printInvoice();
		printer.printQuote();
		printer.printOrder();
	}
	
}
