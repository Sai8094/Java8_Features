package com.lambda;

import java.util.function.Function;

public class ParseInt {
	public static void main(String[] args) {
		Function<String, Integer> parser = Integer::parseInt;
		System.out.println(parser.apply("123") + 10);
	}
}
