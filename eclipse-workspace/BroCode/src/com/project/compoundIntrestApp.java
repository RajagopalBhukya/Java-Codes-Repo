package com.project;

import java.util.Scanner;

public class compoundIntrestApp {

	public static void main(String[] args) {
//		compound interest calculator
		
		Scanner scanner = new Scanner(System.in);
		
		double principal;
		double rate;
		int timeCompound;
		int years;
		double amount;
		
		System.out.println("Enter the principle Amount: ");
		principal = scanner.nextDouble();
		
		System.out.println("Enter the interest Rate (in %): ");
		rate = scanner.nextDouble() / 100;
		
		System.out.println("Enter the no of years timeCompounded: ");
		timeCompound = scanner.nextInt();
		
		System.out.println("Enter the number of years: ");

		years = scanner.nextInt();
//		Formula for Compound interest : A = P[1 + r/n]^nt
		
		amount = principal * Math.pow(1 + rate / timeCompound, timeCompound * years);
		System.out.println(amount + " ₹");
		
		scanner.close();
		

	}

}
