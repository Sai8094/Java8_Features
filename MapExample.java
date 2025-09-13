package com.streamapi;

import java.util.*;
import java.util.stream.*;

public class MapExample {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("Java", "Python", "Stream", "Lambda");
		List<Integer> lengths = words.stream().map(String::length).collect(Collectors.toList());
		System.out.println("String lengths: " + lengths);
	}
}
