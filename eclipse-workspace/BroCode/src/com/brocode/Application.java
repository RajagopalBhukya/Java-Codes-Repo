package com.brocode;


public class Application {

	public static void main(String[] args) {
//		 TODO Auto-generated method stub
//		 variable Declaration and Assign a value it
//		type of data types integer, boolean, Double, String, Short,char, long
//		These are primitive Data types which means the variable can holds a single value.
		
		int age = 20;//integer  contains whole numbers and 32 Bits space. Integer Wrapper 
		double number = 5.5555555; //it contains a decimal values 8bytes space Double Wrapper
		short sh = 10000;//it contains a small number around the 16 bits space min -2^15  and max 2^15-1 Short Wrapper
		boolean value = false;//it contains only true or false values. Boolean Wrapper 
		long data = 987654321L;//It contains more then 10 digit numbers 64 bits space Long Wrapper
		char letter = 'a';//it contains a single character 16bits space. Char Wrapper
		float num = 1.0F;
		
		System.out.println("age : " + age);
		System.err.println("number: " + number);
		System.out.println("short : " + sh);
		System.err.println("Boolean : " + value);
		System.out.println("data : " + data);
		System.err.println("letter : " + letter);
		System.out.println("Floate value: " + num);
	
//	Non Primitive data types also called as Reference data types
//		Array, String, Objects. they can contains Multiple values As Same data types...
		
		String name = "John";//it contains a sequence of characters 4 bytes space + 1 byte for null terminator
		System.err.println("name : " + name);
		
		//array declaration and initialization
//		 	the array can contains multiple values at a time with same data type
int[] numbers = new int[5];//it contains 5 integer values 20 bytes space. the size of the array constant	 
int[] numberArray =  {1, 2, 3, 4, 5};
		numbers[0] = 10;
		numbers[1] = 20;
		numbers[2] = 30;
		numbers[3] = 40;
		numbers[4] = 50;
		
        System.out.println("Array of numbers : " + numbers);
        for(int i = 0 ; i <numbers.length; i++) {
        	System.out.println(numbers[i]);
//        	System.out.println("the Array of numbers are : " + i);
//        	System.out.println("the Array of numbers are : " + numbers);
        }
 
/*we cannot print the whole array without loop if we print the whole 
  array without looping we got the reference of the array Ordered mutable
*/
        String[] nameStrings = new String[5];
        nameStrings[0] = "Lakshmi";
        nameStrings[1] = "Rani";
        nameStrings[2] = "Mani Kumari";
        nameStrings[3] = "Rajagopal";
        nameStrings[4] = "Bhukya";
        System.out.println("Last name: " + nameStrings[4]);
        for(int j = 0; j<nameStrings.length; j++) {
        		if(nameStrings[j]== "Rajagopal") {
//					break; break will work as break the loop if the condition satisfy.
        				continue;//continue work as if the condition satisfy it will skip the point and continue with next
        		}else
        	System.out.println(nameStrings[j]);
}

        String[] names = {"John", "Sam", "Tom", "Alice", "Bob"};
        System.out.println("Array of numbers : " + numberArray);
        System.out.println("Array of names : " + names);
		
	}

}
