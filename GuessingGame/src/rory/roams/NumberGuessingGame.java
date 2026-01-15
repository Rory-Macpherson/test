package rory.roams;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import static java.lang.System.*;

public class NumberGuessingGame {
	private static final int MAX_GUESSES = 12;
	private Scanner s;
	private int number;
	
	public NumberGuessingGame() {
		s = new Scanner(System.in);
	}

	public void start() {
		out.println("**********************************");
		out.println("**      Number Guessing Game    **");
		out.println("**********************************");
		
		//Random rand = new Random();
		ThreadLocalRandom random = ThreadLocalRandom.current();
		
		//number = (int)(Math.random() * 100); //Simple, but error prone
		//number = rand.nextInt(1, 101); //Much better
		number = random.nextInt(1, 101); //The best - more random
		
		boolean notGuessed = true;
		//int counter = 0;
		for (int counter = 0; counter < MAX_GUESSES && notGuessed; counter++) {
			out.println("Guess a number between 1 and 100>");
			
			int guess = Integer.parseInt(s.next());
			
			if (guess == number) {
				out.println("Correct! Well done :)");
				notGuessed = false;
			}else if (guess > number) {
				out.println("Too high!");
			}else {
				out.println("Too low!");
			}
			//counter++;
			out.println("You have " + (MAX_GUESSES - counter) + " tries left.");
		}
		
		if (notGuessed) {
			out.println("Too bad. The correct answer was " + number);
		}
	}
}












