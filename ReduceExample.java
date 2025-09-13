package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class ReduceExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2, 3, 4, 5);
        int product = nums.stream()
                          .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
    }
}
