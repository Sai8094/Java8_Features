package com.optional;
import java.util.Optional;

public class OptionalMap {
    public static void main(String[] args) {
        String name = "java";
        String result = Optional.ofNullable(name)
                                .map(String::toUpperCase)
                                .orElse("UNKNOWN");
        System.out.println(result); 
    }
}
