package com.optional;
import java.util.Optional;

public class OptionalOrElseThrow {
    public static void main(String[] args) {
        String value = null;
        try {
            String result = Optional.ofNullable(value)
                                    .orElseThrow(() -> new IllegalArgumentException("Value is missing"));
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
