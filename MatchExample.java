package com.streamapi;

import java.util.*;
import java.util.stream.*;

class Student {
	String name;
	int score;

	Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
}

public class MatchExample {
	public static void main(String[] args) {
		List<Student> students = Arrays.asList(new Student("Sai", 95), new Student("Anil", 45),
				new Student("Kiran", 30));

		boolean anyHigh = students.stream().anyMatch(s -> s.score > 90);
		boolean allPassed = students.stream().allMatch(s -> s.score >= 35);
		boolean noneFailed = students.stream().noneMatch(s -> s.score < 35);

		System.out.println("Any scored > 90: " + anyHigh);
		System.out.println("All passed: " + allPassed);
		System.out.println("None failed: " + noneFailed);
	}
}
