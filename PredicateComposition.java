package com.functionalInterface;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class PredicateComposition{
    public static void main(String[] args) {
        Predicate<String> lengthGreaterThan5 = s -> s.length() > 5;
        Predicate<String> containsTest = s -> s.contains("test");

        List<String> words = Arrays.asList("testing", "hello", "contest", "java", "lambdaTest");

        List<String> filteredWords = words.stream()
                .filter(lengthGreaterThan5.and(containsTest))
                .collect(Collectors.toList());

        System.out.println("Filtered words: " + filteredWords);
    }
}
