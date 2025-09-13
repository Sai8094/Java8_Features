package com.lambda;

import java.util.*;

public class TimerTask {
	public static void main(String[] args) {
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new java.util.TimerTask() {
			public void run() {
				System.out.println("Task Executed!");
			}
		}, 0, 2000);
	}
}
