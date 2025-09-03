package com.Constructor;


public class Students {
	String name  ;
	int age ;
	double gpa;
	boolean isEnrolled;
	
//	creating a constructor by using class name and pass the arguments 
	 Students(String name, int age,double gpa) {
		this.name = name;
		this.age = age;
		this.gpa = gpa;
		
//the this keyword is used to point out the values the of  particular object (refers to the object currently we are working with)
//when ever we are create a constructor and pass the parameters in it and we have to pass the arguments in object calling 
	}
	 
	 void study() {
		 System.out.println(this.name + "  is Studying!");
	 }
}
