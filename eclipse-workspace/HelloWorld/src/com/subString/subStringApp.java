package com.subString;

import java.util.Scanner;

public class subStringApp {

	public static void main(String[] args) {
		// A method used to extract a portion of a string .substring(startIndex, endIndex)
//		it creates the new string
		
//		String email = "rajagopal5@gmail.com";
//		String userName = email.substring(0, 11);
//		System.out.println(userName);
//		System.out.println(userName.length());
		Scanner scanner = new Scanner(System.in);
		
		String email;
		String userName;
		String domain;
		
		System.out.println("Enter email:");
		email = scanner.nextLine().toLowerCase();
		if(email.contains("@")) {
			userName = email.substring(0, email.indexOf("@"));
			domain = email.substring(email.indexOf("@") + 1);//the + 1 is helpful for to skip the @ and start from gmail.com
			
			System.out.println("This is your user name" + userName);
			System.out.println(domain);
		}else {
			System.out.println("Email must contains @ ");
		}
	
		scanner.close();

	}

}
