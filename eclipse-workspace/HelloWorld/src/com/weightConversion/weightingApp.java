package com.weightConversion;

import java.util.Scanner;

public class weightingApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		convert weight from kg to lbs (pounds)
//		lbs to kg
		
		/*Declare variable first
		 * welcome msg
		 * prompt for user message
		 * option 1 for convert lbs to kgs
		 * option 2 convert kgs to lbs
		 * else print not a valid choice
		 */

		Scanner scanner = new Scanner(System.in);
		
		double weight;
		double newWeight;
		int choice;
		
		System.out.println("Weight conversion program: ");
		System.out.println("1.Convert lbs to kgs: ");
		System.out.println("2.Convert kgs to lbs: ");
		
		System.out.println("Choose an option: ");
		
		choice = scanner.nextInt();
		System.out.println(choice);
		if(choice == 1) {
			System.out.println("Enter the weight in lbs: ");
			weight = scanner.nextDouble();
			newWeight = weight * 0.453592;
			System.out.printf("The new weight in kgs is %.2f: " , newWeight);
		} else if(choice == 2) {
			
			System.out.println("Enter the weight in kgs: ");
			weight = scanner.nextDouble();
			newWeight = weight * 2.20462;
			System.out.printf("The new weight in kgs is %.2f : ", newWeight);
		}else {
			System.out.println("Choose correct option  71.67");
		}
		
		
		scanner.close();
	}

}
