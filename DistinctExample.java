package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class DistinctExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 20, 10, 30, 20, 40);
        List<Integer> distinctNums = nums.stream()
                                         .distinct()
                                         .collect(Collectors.toList());
        System.out.println("Distinct numbers: " + distinctNums);
    }
}
