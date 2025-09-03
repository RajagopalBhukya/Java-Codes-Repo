package com.temperature;

import java.util.Scanner;

public class temperatureApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 
		Scanner scanner = new Scanner(System.in);
		double temp;
		double newTemp;
		String unit;
		System.out.println("Enter temperature: ");
		
		temp = scanner.nextDouble();
		
		System.out.println("Convert to celsius or Fahrenheit ? (C or F): ");
		unit = scanner.next().toUpperCase();
		
		newTemp = (unit.equals("C")) ? (temp - 32) *5/9 : (temp * 5 /9) + 32 ;
		System.out.printf("%.2f %s", newTemp , "°" , unit);
		
		scanner.close();

	}

}
