package com.lambda;

public class LambdaRunnable {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println("Hello from Lambda Runnable!");
        new Thread(r).start();
    }
}
