package com.lambda;

import java.util.function.UnaryOperator;

public class UnaryOperatorExample {
    public static void main(String[] args) {
        UnaryOperator<String> toUpper = String::toUpperCase;
        System.out.println(toUpper.apply("java lambda"));
    }
}
