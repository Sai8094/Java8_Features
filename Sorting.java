package com.functionalInterface;

import java.util.*;

class Person {
    String name;
    int age;
    double salary;

    Person(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

public class Sorting {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("John", 25, 50000),
                new Person("Alice", 22, 60000),
                new Person("Bob", 30, 55000)
        );

        people.sort((person1, person2) -> Integer.compare(person1.age, person2.age));

        System.out.println("Sorted by Age: " + people);
    }
}
