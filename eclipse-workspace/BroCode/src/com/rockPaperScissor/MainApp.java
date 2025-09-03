package com.rockPaperScissor;

import java.util.Random;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		// ROCK PAPER SCISSOR GAME
		
		//DECLARE A VARIABLE
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		
		
		//GET CHOICE FROM THE USER
		String[] choices = {"rock", "paper", "scissors"};
		
		String playerChoice ;
		String computerChoice;
		String playAgain = "yes";
		
		
		do {
			System.out.println("Enter your choice (rock, paper,scissors) : ");
			
			playerChoice = scanner.nextLine().toLowerCase();
			
			
			if(!playerChoice.equals("rock") &&
					!playerChoice.equals("paper") &&
					!playerChoice.equals("scissors")) {
				System.out.println("Invalid choice");
				continue;
			}
			// GET A RANDOM CHOICE FOR THE COMPUTER
			
			computerChoice = choices[random.nextInt(3)];
			System.out.println("Computer Choice: " + computerChoice);
			//CHECK WIN CONDITIONS
			
			if(playerChoice.equals(computerChoice)){
				System.out.println("It's a Tie!");
			}
			else if(playerChoice.equals("rock") && computerChoice.equals("scissors")) {
				System.out.println("You Win!");
			} 
			else if(playerChoice.equals("paper") && computerChoice.equals("rock")) {
				System.out.println("You Win!");
			}
			else if(playerChoice.equals("scissors") && computerChoice.equals("paper")) {
				System.out.println("You Win");
			}
			else {
				System.out.println("You Lose!");
			}
			
			// ASK TO PLAY AGAIN
			
			System.out.println("Play again (yes/no): ");
			
			playAgain = scanner.nextLine().toLowerCase();
			
		} while (playAgain.equals("yes"));
		
		
		//FOOD BYE MESSAGE
		System.out.println("****** Thanks for playing Bye ******");
		scanner.close();
		
	}

}
