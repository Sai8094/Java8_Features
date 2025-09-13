package com.lambda;

import java.util.*;

class Student {
	String name;

	Student(String name) {
		this.name = name;
	}

	public String toString() {
		return name;
	}
}

public class StudentConstructor {
	public static void main(String[] args) {
		String[] names = { "Amit", "Raj", "Sai" };
		List<Student> students = new ArrayList<>();

		for (String n : names) {
			students.add(new Student(n));
		}

		students.forEach(System.out::println);
	}
}
