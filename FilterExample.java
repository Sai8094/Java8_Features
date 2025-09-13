package com.streamapi;

import java.util.*;
import java.util.stream.*;

public class FilterExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 60, 45, 90, 30, 75);
        List<Integer> result = nums.stream()
                                   .filter(n -> n > 50)
                                   .collect(Collectors.toList());
        System.out.println("Numbers > 50: " + result);
    }
}

