package com.optional;
import java.util.Optional;

public class OptionalMultiply {
    public static void main(String[] args) {
        Optional<Integer> num = Optional.of(10);  
        int result = num.map(n -> n * 2).orElse(-1);
        System.out.println("Result: " + result);
    }
}
