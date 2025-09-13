package com.optional;
import java.util.Optional;

public class OptionalOrElse {
    public static void main(String[] args) {
        String email = null;
        String result = Optional.ofNullable(email).orElse("demo@example.com");
        System.out.println("Email: " + result);
    }
}
