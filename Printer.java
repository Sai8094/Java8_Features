package com.lambda;

import java.util.List;

public class Printer {

	void  printMessage(String message) {
		System.out.println(message);
	}
	public static void main(String[] args) {
		Printer print = new Printer();
		List<String> string = List.of("Hello","Java","Langauage");
		string.forEach(print::printMessage);
	}

}
