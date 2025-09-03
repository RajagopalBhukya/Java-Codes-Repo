package com.strings;

public class stringMethodsApp {

	public static void main(String[] args) {
/*  strings are Sequence of characters enclosed with double quotes (" ")
 * These are immutable which means we cannot change the string. once it is created
 * To access the string or to modify the string by using string methods and .length() is one of the 
 * Inbuilt method
 * */
		
		String name = "Rajagopal Bhukya";
		int length = name.length();
//		char letter = name.charAt(0);//to return the index of the individual character in string.
		int index = name.indexOf("B");//returns the index value of the character
		int lastIndex = name.lastIndexOf("a");//returns the last occurrence of the  character
	//	name = name.toUpperCase();
//		name = name.toLowerCase();
		
		name = name.trim();//to remove the white space
		
		name = name.replace("a", "mol");// to replace the specific characters
		
	    boolean	bool = name.isEmpty();//to check the given string is empty or not and gives the output as boolean value
		
	    boolean contain = name.contains("R");//to check the given string contains the character or not
	    
	    System.out.printf("The length of the name is: %s\n", length);
		System.out.println(index);
		System.out.println(name);
		System.out.println("The last index of 'a' is:  " + lastIndex);
		System.out.println(bool);
		System.out.println(contain);
		
		System.out.println(name);
		String name1 = "Rajagopal";
		
		String reverse = "";
		for(int i = name1.length()- 1; i >=0 ; i--) {
			reverse += name1.charAt(i);
			
		}
		System.out.println(reverse);
		
		String original = "Hello";
		String reversing = new StringBuilder(original).reverse().toString();
		System.out.println(reversing);
		System.out.println(original);
		
		String originalString = "PAGILIPODDI";
		
		
		System.out.println(reverseString(originalString));
		
		
	}
	public static String reverseString(String str) {
		if(str.isEmpty()) {
			return str;
		}
		return reverseString(str.substring(1)) + str.charAt(0);
	}

}
