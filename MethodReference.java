package com.lambda;

import java.util.function.BiFunction;

class MainCalculator {
	int multiply(int a, int b) {
		return a * b;
	}
}

public class MethodReference {
	public static void main(String[] args) {
		MainCalculator calculator = new MainCalculator();
		BiFunction<Integer, Integer, Integer> multiplyRef = calculator::multiply;
		System.out.println(multiplyRef.apply(5, 3));
	}
}
