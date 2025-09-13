package com.optional;
import java.util.*;

class Student {
    int id;
    String name;
    Student(int id, String name) {
        this.id = id; this.name = name;
    }
    @Override
    public String toString() {
        return id + " - " + name;
    }
}

public class OptionalStudentExample {
    private static List<Student> students = Arrays.asList(
        new Student(1, "Sai"),
        new Student(2, "Anil"),
        new Student(3, "Kiran")
    );

    public static Optional<Student> findStudentById(int id) {
        return students.stream()
                       .filter(s -> s.id == id)
                       .findFirst();
    }

    public static void main(String[] args) {
        Optional<Student> student = findStudentById(2);
        student.ifPresent(s -> System.out.println("Found: " + s));

        Optional<Student> notFound = findStudentById(10);
        notFound.ifPresent(s -> System.out.println("Found: " + s));  
    }
}
