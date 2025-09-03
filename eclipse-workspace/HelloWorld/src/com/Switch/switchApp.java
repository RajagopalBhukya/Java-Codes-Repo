package com.Switch;

import java.util.Scanner;

public class switchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*	Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the day of the week : ");
		
		String day = scanner.nextLine();
		
			   day = day.substring(0, 1).toUpperCase() + day.substring(1).toLowerCase();
		
		switch(day){*/
//			case "Monday" -> System.out.println("Its a week day");
//			case "Tuesday" -> System.out.println("Its a week day");
//			case "Wednesday" -> System.out.println("Its a week day");
//			case "Thursday" -> System.out.println("Its a week day");
//			case "Friday" -> System.out.println("Its a week day");
//			case "Saturday" -> System.out.println("Its a weekend");
//			case "Sunday" -> System.out.println("Its a weekend");
//			default -> System.out.println("It is not a day");
		
//		Another method to with the above code in much shorter way
/*		case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" ->
			System.out.println("It is a week day " + day);
		case "Saturday", "Sunday" ->
			System.out.println("It is a weekend " + day);
		default -> System.out.println("It is not a day " + day );	
		
		
		}*/
		Scanner scanner = new Scanner(System.in);
		double number1;
		double number2;
		char operator;
		double result = 0;
		boolean isValidOperation = true;
		System.out.println("Enter the first number: ");
		number1 = scanner.nextDouble();
		System.out.println("Enter an Operator: (+ , -, *, /, ^, %)");
		operator = scanner.next().charAt(0);
		
		System.out.println("Enter the Second number: ");
		number2 = scanner.nextDouble();
		
		switch(operator){
		      case '+' -> result = number1 + number2;
		      case '-' -> result = number1 - number2;
		      case '*' -> result = number1 * number2;
		      case '/' -> {
		    	  if(number2 == 0) {
		    		  System.out.println("Cannot divided by Zero");
		    		  isValidOperation  = false;
		    	  }else {
		    		  result = number1 / number2;
		    	  }
		      }//result = number1 / number2;
		      case '^' -> result = Math.pow(number1, number2);
		      case '%' -> result = number1 % number2;
		      default ->{
		    	  System.out.println("Invalid operator");
		    	  isValidOperation = false;
		      }
		      
		}
//		 System.out.println(result);
		if(isValidOperation) {
			System.out.println(result);
		}
		
		
		scanner.close();

	}

}
