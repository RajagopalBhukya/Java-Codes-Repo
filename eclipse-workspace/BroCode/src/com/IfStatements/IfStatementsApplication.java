package com.IfStatements;

import java.util.Scanner;

public class IfStatementsApplication {
// if statements are a block of code which can run the block if the given condition is true
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int age = 18 ;
//		
//		if(age <=10) {
//			System.out.println("You dont have Eligibility for the voting");
//		}
//		else if(age < 18) {
//			System.out.println("Your  not Eligible for the voting");
//		}
//		else if(age >= 18) {
//			System.out.println("Your eligible for the voting");
//		}
		
		Scanner scanner = new Scanner(System.in);
		
		String name;
		int age;
		boolean isStudent;
		
//		System.out.println("Please Enter Your details");
		
		System.out.println("Please Enter Name: ");
		name = scanner.nextLine();
//		scanner.nextLine();
		System.out.println("Please Enter Age: ");
		age = scanner.nextInt();
		System.out.println("Your a student or not (true/false): ");
		isStudent = scanner.nextBoolean();
		if(name.isEmpty()) {
			
			System.out.println("You didnt Enter your name:! 😡 ");
		}else {
			System.out.println("Hello " + name + "! 😊");
		}
		
		if(age >= 65) {
			System.out.println("Your a senior ! 🥸");
		}
		
		else if(age >= 18) {
			System.out.println("Your a Adult: ! 🤠");
		}
		
		else if(age < 0) {
			System.out.println("Your not Born yet ! 🤡");
		}else if(age == 0) {
			System.out.println("Your a Baby : ! 👶");
		}
		else {
			System.out.println("Your a child ! 👵");
		}
		
		if(isStudent) {
			System.out.println("You'r a student ! 🧑‍🎓");
		}
		else {
			System.out.println("You'r not a student! 🧑‍✈️");
		}
		
		scanner.close();		
	
	}

}
