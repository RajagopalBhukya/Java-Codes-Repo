package com.randomClass;

import java.util.Random;

public class randomApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//	GTop import a Random class and create a new object for it
		Random random = new Random();
		
		int number; Double number1;
		
		Boolean number2 ;Integer number3;
		
		
		number = random.nextInt(-100, 1000);
		number1 = random.nextDouble(0,6);
		number2 = random.nextBoolean();
		number3 = random.nextInt(10, 15);
		
		
		System.out.println(number); 
		System.out.println(number1);
		System.out.println(number2);
		System.out.println(number3);
		
		System.out.println("Flipping a coin for toss Heads / tails:  ");
		
		Boolean isHeads;
		
		isHeads = random.nextBoolean();
		
		if(!isHeads) {
			System.out.println("Tails");
		}else {
			System.out.println("Heads");
		}
		
		
		
		
		
	}

}
