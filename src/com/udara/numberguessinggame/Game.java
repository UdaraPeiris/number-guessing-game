package com.udara.numberguessinggame;

import java.util.Random;
import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Game {
    private int targetNumber;
    private int maxAttempts = 0;

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();

    public void start() {
        displayWelcomeMessage();
        selectDifficulty();
        generateRandomNumber();
        playGame();
    }

    private void playGame()
    {
        int attempts = 0;
        while ( attempts < maxAttempts)
        {
            System.out.println("Attempts remaining: " + (maxAttempts - attempts));
            System.out.println("Enter your guess:");

            String userInput = scanner.nextLine();
            int userGuess;

            try {
                userGuess = parseInt(userInput);
            } catch (NumberFormatException e) {
                System.out.println("Enter valid input.");
                continue;
            }

            if (userGuess < 1 || userGuess > 100)
            {
                System.out.println("Please enter a number between 1 and 100.");
                continue;
            }

            attempts++;

            if (targetNumber == userGuess)
            {
                System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                return;
            }
            else if (userGuess < targetNumber) {
                System.out.println("Incorrect! The number is greater than " + userGuess + ". You have another " + (maxAttempts - attempts) + " attempts.");
            }
            else {
                System.out.println("Incorrect! The number is less than " + userGuess +". You have another " + (maxAttempts - attempts) + " attempts.");
            }
        }
        System.out.println("Game Over!");
        System.out.println("The correct number was: " + targetNumber);
    }

    private void generateRandomNumber()
    {
        targetNumber = random.nextInt(100) + 1;
    }

    private void displayWelcomeMessage()
    {
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
    }

    private void selectDifficulty()
    {
        System.out.println("\nPlease select the difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");

        while (true) {
            System.out.println("\nEnter your choice:");

            String difficultyInput = scanner.nextLine();
            int difficultyChoice;

            try {
                difficultyChoice = parseInt(difficultyInput);
            }
            catch (NumberFormatException e)
            {
                System.out.println("Enter valid input.");
                continue;
            }

            Difficulty difficulty = getDifficulty(difficultyChoice);

            if (difficulty == null) {
                System.out.println("Invalid choice! Select 1, 2 or 3.");
                continue;
            }
            maxAttempts = difficulty.getAttempts();
            System.out.println("\nYou selected: " + difficulty);
            break;
        }
        System.out.println("You have " + maxAttempts + " chances.");
    }

    private Difficulty getDifficulty(final int choice)
    {
        return switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            default -> null;
        };
    }
}
