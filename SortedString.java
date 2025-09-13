package com.streamapi;

import java.util.*;
import java.util.stream.*;

public class SortedString {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Sai", "Anil", "Kiran", "Vijay");
        List<String> sortedNames = names.stream()
                                        .sorted()
                                        .collect(Collectors.toList());
        System.out.println("Sorted names: " + sortedNames);
    }
}

