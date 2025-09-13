package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class LimitSkipExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2, 4, 6, 8, 10, 12, 14);
        List<Integer> result = nums.stream()
                                   .skip(2)
                                   .filter(n -> n % 2 == 0)
                                   .limit(3)
                                   .collect(Collectors.toList());
        System.out.println("After skip(2) & limit(3) evens: " + result);
    }
}
