package com.lambda;

interface Button {
    void onClick();
}

public class Event{
    public static void main(String[] args) {
        Button btn = () -> System.out.println("Button Clicked!");
        btn.onClick();
    }
}

