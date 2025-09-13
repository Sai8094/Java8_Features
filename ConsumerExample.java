package com.functionalInterface;

import java.util.*;
import java.util.function.*;

public class ConsumerExample{
    public static void main(String[] args) {
        List<String> names = Arrays.asList("apple", "banana", "cherry");

        Consumer<String> printUpper = str -> System.out.println(str.toUpperCase());

        names.forEach(printUpper);
    }
}
