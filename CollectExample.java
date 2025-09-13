package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class CollectExample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
        Set<Integer> set = nums.stream()
                               .collect(Collectors.toSet());
        System.out.println("Set: " + set);
    }
}
