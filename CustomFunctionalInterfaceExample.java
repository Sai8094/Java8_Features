package com.functionalInterface;

@FunctionalInterface
interface SquareInterface {
    int square(int n);

    default void printSquare(int n) {
        System.out.println("Square of " + n + " = " + square(n));
    }
}

public class CustomFunctionalInterfaceExample {
    public static void main(String[] args) {
        SquareInterface square = x -> x * x;

        square.printSquare(6);
    }
}

