package com.functionalInterface;

import java.util.function.BiFunction;

public class BiFunctionExample {
    public static void main(String[] args) {
        BiFunction<String, String, String> concat = (s1, s2) -> s1 + " " + s2;

        System.out.println("Concatenated: " + concat.apply("Hello", "World"));
    }
}


