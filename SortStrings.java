package com.lambda;

import java.util.*;

public class SortStrings {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Apple", "Mango", "Banana", "Cherry");

		// Lambda sort reverse alphabetical
		list.sort((a, b) -> b.compareTo(a));

		System.out.println("Reverse Sorted: " + list);
	}
}
