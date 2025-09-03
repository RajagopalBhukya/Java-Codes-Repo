package com.printf;

public class printfApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		printf method is used to format the output
//		%[flags][width][.precision][specifier-charecter]
		/* for string format %s
		 * for character %c
		 * for integer %d
		 * for double or float number %f
		 * */
		
		String name = "Realme";
		char firstLetter = 'R';
		int items = 20;
		double width = 6.5;
		boolean isSmartPhone = true;
		
		System.out.printf("Hello %s\n", name);
		System.out.printf("the starting letter is %c \n", firstLetter);
		System.out.printf("the number of items are: %d \n",items );
		System.out.printf("tidth of the phone is: %f \n",width);
		System.out.printf("Smart Mobile: %b \n", isSmartPhone);
		
//		if we want to add more variables in same line of code by using printf
		
		System.out.printf("%s mobile is %f wide \n", name, width);
		
//		.precision is used to show only one value or multiple numbers  after the point
		
		double point= 2.6;
		
		System.out.printf("%.10f", point);

	}

}
