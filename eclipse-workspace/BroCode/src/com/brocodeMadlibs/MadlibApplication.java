package com.brocodeMadlibs;

import java.util.Scanner;

public class MadlibApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Please fill in the blanks with the help of scanner method: ");
		Scanner scanner = new Scanner(System.in);
		
		String Adjective1;
		String verb1;
		int someRandomNumber;
		String Adjective2;
		String verb2;
		
		System.out.println("Please Enter a Adjective : ");
		Adjective1 = scanner.nextLine();
		System.out.println("Please Enter verb1: ");
		verb1 = scanner.nextLine();
		System.out.println("Please Entera Number: ");
		someRandomNumber = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Please Enter a Adjective: ");
		Adjective2 = scanner.nextLine();
		System.out.println("please Enter a verb: ");
		verb2 = scanner.nextLine();
		
		
		System.out.println("Today i went to the " + Adjective1 + " It was Awesome Experience");
		System.out.println("After that me and my " + verb1 + " Went to the Dinner");
		System.out.println("The bill amount is " + someRandomNumber + "INR Rupees");
		System.out.println("then i feel very happy and my " + Adjective2 +" is gone.");
		System.out.println("now  i feel very " + verb2 + " to be a part of this.");
		
		scanner.close();
		

	}

}
