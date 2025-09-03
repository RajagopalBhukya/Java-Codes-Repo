package com.MathOperations;

import java.util.Scanner;

public class mathApplication {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println(Math.PI);
//		System.out.println(Math.E);
		
//		double result = 10;
//		double result1 = Math.pow(result, 2);
//		int num = 10;
//		double number1 =  Math.sqrt(num);
//		
//		double number;
//		
//		number = Math.round(4.5000);
//		System.out.println(number);
		
//		System.out.println(number1);
		
//		System.out.println(result1);
		
//		Integer number1 = 128;
//		Integer number2 = 128;
//		
//		
//		System.out.println(number1==number2);
		
//		Example of Hypotenuse Math.sqrt(a² + b²)
		
		Scanner scanner = new Scanner(System.in);
//		
//		Double a;
//		Double b;
//		Double c;
//		
//	System.out.println("Please Enter the side a: ");
//	a = scanner.nextDouble();
//	
//	System.out.println("Please enter the side b: ");
//	b = scanner.nextDouble();
//	
//	c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
//	
//	System.out.println("The Hypetonuse Side c is " + c + " cm");
//	Example for circumference  Formula : 2 * PI * radius
		
//  Area to find the area Formula: PI * Math.pow(radius, 2 )
		
// To find the volume Formula : (4/3) * PI* (radius² + 3²)
		
		double radius;
		Double circumference;
		Double area;
		Double volume;
		
		System.out.println("Enter the Radius: ");
		radius = scanner.nextDouble();
		
		circumference = 2 * Math.PI * radius;
		
		System.out.printf("circumference : %.1fcm \n" , circumference );
		area = 2 * Math.pow(radius, 2);
		
		System.out.printf("The area of the circle is : %.1fcm \n " , area );
		
		volume = (4/3) * Math.PI * Math.pow(radius,2);
		
		System.out.printf("the volume of the circle is : %.1fcm \n" , volume );
		
	
	
	scanner.close();
	
	}

}
