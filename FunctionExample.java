package com.functionalInterface;

import java.util.function.Function;

public class FunctionExample {
	public static void main(String[] args) {
		Function<Double, Double> circleArea = r -> 3.14 * r * r;

		double area = circleArea.apply(5.0);

		System.out.println("Area of circle with radius 5: " + area);
	}
}
