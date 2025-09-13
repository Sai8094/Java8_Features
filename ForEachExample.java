package com.streamapi;
import java.util.*;

public class ForEachExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Sai", "Anil", "Kiran", "Vijay");
        names.forEach(System.out::println);
    }
}
