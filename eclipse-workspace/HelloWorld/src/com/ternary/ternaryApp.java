package com.ternary;



public class ternaryApp {

	public static void main(String[] args) {
		
       //ternary operator ? = Return 1 of 2 values if a condition is true
	  // variable = (condition) ? ifTrue : ifFalse;
//		int score = 70;
		
//		if(score >= 60) {
//			System.out.println("Pass");
//		}else {
//			System.out.println("Fail");
//		} Instead of if else statement we can use ternary operator
		
//		String passorFailString = (score >= 60) ? "pass" : "Fail";
//		System.out.println(passorFailString);
//		int number = 3;
//		
//		String evenorOdd = (number % 2 == 0) ? "Even" : "Odd" ;
//		System.out.println(evenorOdd);
		int hours = 10;
		String timeOfDay = (hours < 12) ? "AM" : "PM";
		System.out.println(timeOfDay);
		
		int income = 6000;
		double taxRate = (income >= 40000) ?  0.25: 0.15;
		
		
		System.out.println(taxRate);
		
		
	}

}
