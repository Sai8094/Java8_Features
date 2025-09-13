package com.streamapi;
import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class MaxSalaryExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Sai", 50000),
            new Employee("Anil", 60000),
            new Employee("Kiran", 45000)
        );

        double maxSalary = employees.stream()
                                    .map(emp -> emp.salary)
                                    .max(Double::compare)
                                    .orElse(0.0);

        System.out.println("Max Salary: " + maxSalary);
    }
}
