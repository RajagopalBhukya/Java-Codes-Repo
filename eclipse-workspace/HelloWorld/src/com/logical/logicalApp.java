package com.logical;

import java.util.Scanner;

public class logicalApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Logical operators are used to check the one or more conditions
		 * && ->And operator both the conditions must be true
		 * || ->OR operator any one condition true it will print true
		 * != -> NOT operator which is vise versa if condition true it will print false if 
		 * falls it will print true
		 */
		/*
		double temperature = 24;
		boolean sunny = true;
		if(temperature <= 30 && temperature >=0 && sunny) {
			System.out.println("the weather is good");
		}else {
			System.out.println("the weather is too hot");
		}
		*/
		Scanner scanner = new Scanner(System.in);
//		user name must be 4-12 characters
//		user name cannot contain spaces or special characters
		String userName ;
		System.out.println("Enter the new User name: ");
		userName = scanner.nextLine();
		if(userName.length() < 4 || userName.length() > 12) {
			System.out.println("User Name must be between 4 - 12 characters");
		}else if(userName.contains(" ") || userName.contains("_")) {
			System.out.println("User name cannot contain Spaces or underscores");
		}
		
		else {
			System.out.println("Welcome " + userName);
		}
		
		scanner.close();
		
		

	}

}
