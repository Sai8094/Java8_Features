package com.lambda;

@FunctionalInterface
interface MessagePrinter {
	void print(String msg);
}

public class PrinterExample {
	static void staticPrint(String msg) {
		System.out.println("Static: " + msg);
	}

	void instancePrint(String msg) {
		System.out.println("Instance: " + msg);
	}

	public static void main(String[] args) {
		MessagePrinter lambdaPrinter = m -> System.out.println("Lambda: " + m);
		lambdaPrinter.print("Hello");

		MessagePrinter staticPrinter = PrinterExample::staticPrint;
		staticPrinter.print("Hello");

		PrinterExample obj = new PrinterExample();
		MessagePrinter instancePrinter = obj::instancePrint;
		instancePrinter.print("Hello");
	}
}
