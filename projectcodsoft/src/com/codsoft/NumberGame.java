package com.codsoft;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int numberToGuess = (int) (Math.random()*100);
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome to the Number Game!");
        System.out.println("Guess the number between 1 and 100.");

        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            System.out.println(numberToGuess);
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low!");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high!");
            } else {
                System.out.println("Congratulations! You guessed the number.");
                System.out.println("Total attempts: " + attempts);
            }
        }

        sc.close();

	}

}
