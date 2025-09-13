package com.functionalInterface;

import java.util.*;

public class OptionalExample {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(5, 10, 15, 20);

		Optional<Integer> max = list.stream().max(Integer::compareTo);

		System.out.println("Max value: " + max.orElse(-1));

		List<Integer> emptyList = new ArrayList<>();
		Optional<Integer> maxEmpty = emptyList.stream().max(Integer::compareTo);

		System.out.println("Max in empty list: " + maxEmpty.orElse(-1));
	}
}
