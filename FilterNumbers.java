package com.lambda;

public class FilterNumbers {
    public static void main(String[] args) {
        int[] arr = {-5, 3, 0, 8, -2, 7};

        Runnable filter = () -> {
            for (int n : arr) {
                if (n > 0) System.out.println(n);
            }
        };

        filter.run();
    }
}
