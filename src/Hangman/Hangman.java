package Hangman;

import java.util.*;

public class Hangman {
    private static final List<String> WORDS = Arrays.asList("python", "java", "javascript", "kotlin");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("HANGMAN");

        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: ");
            String command = scanner.nextLine();
            if ("exit".equals(command)) {
                break;
            } else if ("play".equals(command)) {
                playGame(scanner);
            }
        }
    }

    private static void playGame(Scanner scanner) {
        Random random = new Random();
        String word = WORDS.get(random.nextInt(WORDS.size()));

        char[] guessed = new char[word.length()];
        Arrays.fill(guessed, '-');
        Set<Character> tried = new HashSet<>();
        int attempts = 8;

        while (attempts > 0) {
            System.out.println();
            System.out.println(new String(guessed));
            System.out.print("Input a letter: ");
            String input = scanner.nextLine();

            if (input.length() != 1) {
                System.out.println("You should input a single letter");
                continue;
            }

            char letter = input.charAt(0);
            if (letter < 'a' || letter > 'z') {
                System.out.println("Please enter a lowercase English letter");
                continue;
            }

            if (tried.contains(letter)) {
                System.out.println("You've already guessed this letter");
                continue;
            }

            tried.add(letter);

            if (word.indexOf(letter) == -1) {
                System.out.println("That letter doesn't appear in the word");
                attempts--;
            } else {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == letter) {
                        guessed[i] = letter;
                    }
                }
                if (new String(guessed).equals(word)) {
                    System.out.println("\nYou guessed the word " + word + "!");
                    System.out.println("You survived!");
                    return;
                }
            }
        }

        System.out.println("You lost!");
    }
}