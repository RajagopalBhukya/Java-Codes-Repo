package com.Arthematic;

public class ArthematicApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Arthematic operations are +, -, and *, % , /
		
		
		/* Increment and decrement 
		 * ++ pre Increment and post Increment ++
		 * -- pre Decrement and post Decrement --;
		 * */
		
		int X = 10;
		int y = 2;
		
		System.out.println( X++ + y++ +  " Post Increment: and Addition: ");
		
		System.out.println("X value after post Increment: " + X +" y value after post Increment: " + y);
		System.out.println(X-- - --y);
		System.out.println(y);
		
		/* Multiplication and division
         * * Multiplication / Division
         * */
		int A = 10;
		int B = 5;
		System.out.println( "Multiplication " + A * B);
		System.out.println("Division " + A / B);
		System.out.println("Modulous Reminder  " + A % B);

//BODMAS (Bracket of divison Multiplication Addition Subtraction) 
//Rule or PAMDAS(Paranthesis Multiplication Division Addition Subtraction ) Rule
//		
	}

}
