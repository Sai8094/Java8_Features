package com.lambda;

import java.util.*;

public class ArraySorting {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java", "Python", "C", "Go");
        list.sort(String::compareTo);
        System.out.println(list);
    }
}

