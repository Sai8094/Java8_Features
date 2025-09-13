package com.lambda;

import java.util.function.BiFunction;

class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name; this.age = age;
    }
    public String toString() {
        return name + " " + age ;
    }
}

public class ConstructorReferenceExample {
    public static void main(String[] args) {
        BiFunction<String, Integer, Person> person = Person::new;
        Person p = person.apply("Sai", 22);
        System.out.println(p);
    }
}

