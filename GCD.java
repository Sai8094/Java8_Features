package com.lambda;

import java.util.function.BiFunction;

public class GCD {
	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> gcd = (a, b) -> {
			while (b != 0) {
				int t = b;
				b = a % b;
				a = t;
			}
			return a;
		};

		System.out.println("GCD: " + gcd.apply(54, 24));
	}
}
