package com.broCode;

import java.util.Scanner;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//User input in java Scanner method it is a predefined class in java 
		// takes the integer values..
		/* if we use the nextInt after that we want another input from the user as string input 
		 * then we have to use the nextLine() method for not skipping the next line  and not throwing  
		 * any error
		 * */
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name = scanner.nextLine();//the next line takes the text as it is with the spaces
		System.out.println("your name is " + name);
		
		System.err.println("Enter full name: ");
		String fullName = scanner.nextLine();
		System.out.println("Full Name: " + fullName); // the scanner.next will skip the Remaining text if the space occur.
		
		
		System.err.println("Enter your Age: ");
		int age = scanner.nextInt();
		System.out.println("I am " + age + " Years old");
		 scanner.nextLine();
		
		System.out.println("Please Enter your last name : ");
		String surNAme = scanner.nextLine();
		System.err.println("Last name is : " + surNAme);
		
		System.err.println("Enter your cgpa: ");
		double marks = scanner.nextDouble();
		System.out.println("my GPA is   " + marks);
		
		
		scanner.close();
		

	}

}
