package com.streamapi;
import java.util.*;
import java.util.stream.*;

public class CountExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anil", "Sai", "Arun", "Vijay", "Asha");
        long count = names.stream()
                          .filter(n -> n.startsWith("A"))
                          .count();
        System.out.println("Names starting with A: " + count);
    }
}
