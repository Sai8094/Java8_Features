package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class PeekExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evens = nums.stream()
                                  .filter(n -> n % 2 == 0)
                                  .peek(n -> System.out.println("Filtered even: " + n))
                                  .collect(Collectors.toList());
        System.out.println("Collected evens: " + evens);
    }
}
