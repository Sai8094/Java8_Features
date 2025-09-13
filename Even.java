package com.lambda;

import java.util.function.Predicate;

public class Even {

	static boolean isEven(int num) {
		return num % 2==0;
	}
	public static void main(String[] args) {
		Predicate<Integer> even = Even::isEven;
		System.out.println(even.test(9));
	}
}
