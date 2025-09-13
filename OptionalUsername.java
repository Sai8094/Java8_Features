package com.optional;
import java.util.Optional;

public class OptionalUsername {
    public static Optional<String> getUsername(String username) {
        return Optional.ofNullable(username);
    }

    public static void main(String[] args) {
        System.out.println(getUsername("Sai"));   
        System.out.println(getUsername(null));   
    }
}
