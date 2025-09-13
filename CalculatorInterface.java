package com.lambda;

@FunctionalInterface
interface Calculator {
	int calculate(int a, int b);
}

public class CalculatorInterface {

	public static void main(String[] args) {
		Calculator add = (a, b) -> a + b;
		Calculator difference = (a, b) -> a - b;
		Calculator product = (a, b) -> a * b;
		Calculator division = (a, b) -> a / b;

		System.out.println(add.calculate(3, 7));
		System.out.println(difference.calculate(3, 7));
		System.out.println(product.calculate(3, 7));
		System.out.println(division.calculate(3, 7));

	}

}
