package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class FindExample {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java", "Python", "Lambda", "Stream");

        Optional<String> result = words.stream()
                                       .filter(s -> s.length() > 5)
                                       .findFirst();

        result.ifPresent(s -> System.out.println("First string > 5 chars: " + s));
    }
}
