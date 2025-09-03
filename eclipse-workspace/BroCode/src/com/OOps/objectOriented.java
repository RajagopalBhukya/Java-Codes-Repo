package com.OOps;

public class objectOriented {
	
	public static class Car extends blueprint{
		@Override
		void Engin() {
			System.out.println("This is new Engine Behaviour");
		}
	}

	public static void main(String[] args) {
//		blueprint car = new blueprint();
		
		System.out.println("It is OOPs concept");
		
		blueprint carBlueprint = new blueprint();
		
		Car myCar = new Car();
		
		myCar.Engin();
		
		
	System.out.println(carBlueprint.name + " " + carBlueprint.price + " " + carBlueprint.year);
	
	carBlueprint.name = "BMW";
	System.out.println(carBlueprint.name);
		
//	calling methods to use them 
	
	carBlueprint.Engin();
		
		//		we can change the attributes by accessing them 
//		car.isRunning = true;
//		System.out.println(car.name);
//		System.out.println(car.model);
//		System.out.println(car.year);
//		System.out.println(car.price);
//		System.out.println(car.isRunning);		
//		
//	car.start();
//	System.out.println(car.isRunning);
//	car.stop();
//	System.out.println(car.isRunning);
//	
//	car.drive();
	}

}
