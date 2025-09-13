package com.lambda;

import java.util.function.Function;

public class EvenOrOdd {

	public static void main(String[] args) {
		Function<Integer, String> output = n ->(n%2 ==0)?"Even" :"Odd";
		System.out.println(output.apply(7));
	}

}
