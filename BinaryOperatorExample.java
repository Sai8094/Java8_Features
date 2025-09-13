package com.lambda;

import java.util.function.BinaryOperator;

public class BinaryOperatorExample {
	public static void main(String[] args) {
		BinaryOperator<Integer> max = Integer::max;
		System.out.println(max.apply(10, 20));
	}
}
