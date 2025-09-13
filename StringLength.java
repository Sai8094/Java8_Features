package com.lambda;

import java.util.function.Predicate;

public class StringLength {

	public static void main(String[] args) {
		Predicate<String> length = s -> s.length() > 5;
		System.out.println(length.test("Hello"));
	}

}
