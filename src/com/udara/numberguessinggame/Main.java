package com.udara.numberguessinggame;

import java.util.Scanner;

public class Main {
        public static void main(String[] args)
        {
            Scanner scanner = new Scanner(System.in);
            Game game = new Game();

            while (true) {
                game.start();

                System.out.println("Do you want to play again? (Y/N):");
                String userInput = scanner.nextLine().trim().toUpperCase();

                switch (userInput) {
                    case "Y" , "YES" -> {
                        continue;
                    }
                    case "N", "NO" -> {
                        return;
                    }
                    default -> {
                        System.out.println("Invalid choice! Please enter Y or N.");
                    }
                };
                break;
            }
        }
}
