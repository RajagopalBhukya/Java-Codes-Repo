package com.ShoppingCart;
import java.util.*;
public class shoppingCartApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		String item;
		double price;
		int quantity;
		char currency = '$';
		double total;
		
		System.out.println("What item would you like to Buy? ");
		item = scanner.nextLine();
		
		System.out.println("What is the price for Each? ");
		price  = scanner.nextDouble();
		
		System.out.print("How many would you Like? ");
		quantity = scanner.nextInt();
		 
		total = price * quantity;
		
		System.out.println("\nYou have bought " + quantity + " " + item + "/s");
		System.out.println("Your Total is  " + currency + total);
		
		scanner.close();
	}

}
