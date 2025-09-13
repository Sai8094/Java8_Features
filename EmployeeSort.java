package com.lambda;

import java.util.Arrays;
import java.util.List;

class Employee{
	Integer id;
	String name;
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}

}
public class EmployeeSort {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee(12, "Ram"), new Employee(11, "Roy"));
		employees.sort((employee1, employee2) -> Integer.compare(employee1.id, employee2.id));
		employees.forEach(System.out::println);
	}

}
